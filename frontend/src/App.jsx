import './App.css'
import { useEffect, useState } from 'react'
import WeatherCardContainer from './components/WeatherCardContainer'
import OutfitSuggestionContainer from './components/OutfitSuggestionContainer'

// weather grid to include
// left to right order -> icon, temp, wind speed, cloud%, feels like, precipitation

export default function App() {

  const [weatherData, setWeatherData] = useState(null);
  const [outfitData, setOutfitData] = useState(null);

  useEffect(() => {
    
    const fetchAndSetData = async () => {
      try {
        const locationResponse = await fetch("/api/v1/location-data");
        if (!locationResponse.ok) {
          throw new Error("Failed to Fetch Location Data");
        }
        const locationJSON = await locationResponse.json();

        const lat = locationJSON.lat;
        const lon = locationJSON.lon;

        const weatherResponse = await fetch(`/api/v1/weather-data?lat=${lat}&lon=${lon}`);
        if (!weatherResponse.ok) {
          throw new Error("Failed to Fetch Weather Data");
        }
        const weatherJSON = await weatherResponse.json();

        const feelsLike = weatherJSON.main.feels_like;
        const outfitResponse = await fetch(`api/v1/calculation?feelsLike=${feelsLike}`);
        if (!outfitResponse.ok) {
          throw new Error("Failed to Fetch Outfit Data");
        }
        const outfitJSON = await outfitResponse.json();

        // React batches STATE RENDERS in the SAME + SYNCHRONOUS execution context 
        // (each "item" in the call stack)
        // thus having await in between will cause multiple renders
        setWeatherData(weatherJSON);
        setOutfitData(outfitJSON);

      } catch (err) {
        console.error(err);
      }
    }
    fetchAndSetData();
  }, []);

  return (
    <>
      <header className="header">
        <img src="logo.png" alt="Run Ready Logo" />
        <p>Run Ready</p>
      </header>
      <div className="container">
          <div className="upper-site-container">
            <div className="motto-container">
              <h1>
                  Run Ready <br />
                  Weather or Not
              </h1>
              <p>
                Smart, weather-based outfit tips to keep every run comfortable.
              </p>
            </div>
            
            {weatherData ? <WeatherCardContainer weatherData={weatherData} /> : <p>NOT FOUND</p>}
        </div>
        <OutfitSuggestionContainer outfitData={outfitData} />
      </div>
    </>
  )   
}