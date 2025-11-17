import './WeatherCardContainer.css'

export default function WeatherCardContainer( {weatherData: {
    weather, main, wind, clouds
}} ) {

    const description = weather[0].description;
    const capitalizedDescription = description.split(' ').map(word => word[0].toUpperCase() + word.slice(1)).join(' ');

    return (
        <div className="weather-card-container">
            <p className="weather-card-container-title">Real-Time Weather</p>
            <div className="weather-data-grid">
                <WeatherCard className="icon">
                    <img className="weather-icon"src={`https://openweathermap.org/img/wn/${weather[0].icon}@2x.png`} alt="Weather icon" />
                    <p className="display-info-title">{capitalizedDescription}</p>
                </WeatherCard>

                <WeatherCard className="temp">
                    <p className="display-info-title">{"Temperature"}</p>
                    <WeatherCardInfo displayedInfo={main.feels_like} label="Feels Like" unit="°F"/>
                    <WeatherCardInfo displayedInfo={main.temp} label="Current" unit="°F"/>
                </WeatherCard>

                <WeatherCard className="wind">
                    <p className="display-info-title">{"Wind Speed"}</p>
                    <WeatherCardInfo displayedInfo={wind.speed} unit="mph" />
                </WeatherCard>

                <WeatherCard className="cloudiness">
                    <p className="display-info-title">{"Cloudiness"}</p>
                    <WeatherCardInfo displayedInfo={clouds.all} unit="%" />
                </WeatherCard>

                <WeatherCard className="humidity">
                    <p className="display-info-title">{"Humidity"}</p>
                    <WeatherCardInfo displayedInfo={main.humidity} unit="%" />
                </WeatherCard>
            </div>
        </div>
    )
}

function WeatherCard({ className, children }) {
    return (
        <div className={`weather-card ${className}`}>
            {children}
        </div>
    )
}

function WeatherCardInfo({ displayedInfo, label, unit }) {
    const info = typeof displayedInfo === 'number' ? Math.round(displayedInfo) : displayedInfo;

    return (
        <div className="weather-card-info">
            <p className="description">{info}{unit}</p>
            {label && <p className="label">{label}</p>}
        </div>
    )
}