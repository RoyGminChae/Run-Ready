import './OutfitSuggestionContainer.css';

export default function OutfitSuggestionContainer({ outfitData }) {

    if (!outfitData) {
        return <div className="outfit-suggestion-container">Loading outfit suggestions...</div>;
    }

    function toUpperCaseSentence(str) {
        return str.split(' ').map(str => str[0].toUpperCase() + str.slice(1)).join(' ');
    }

    const cleanedItemStringArray = Object.entries(outfitData).map(([category, item]) => {
                    if (!item) return null;

                    if (category == 'innerTop') { // item is object
                        return item['type'] + ' ' +
                            (item['isShortSleeve'] ? 'short sleeve shirt' : 'long sleeve shirt');

                    } else { // item is String
                        return item;
                    }
                }).filter(itemString => itemString != null); // all lowercase

    const itemObjectArray = cleanedItemStringArray.map(itemString => {
        let imageURLSubstring = itemString.replaceAll(' ', '-');

        let fileType = 'svg';
        if (imageURLSubstring == 'neck-gaiter' || imageURLSubstring == 'thermal-joggers' 
            || imageURLSubstring == 'fleece-lined-joggers') {
            fileType = 'png';
        }

        if (imageURLSubstring.includes('shorts')) {
            imageURLSubstring = 'shorts';
        }
        if (imageURLSubstring.includes('long-sleeve')) {
            imageURLSubstring = 'long-sleeve-shirt';
        }
        if (imageURLSubstring.includes('short-sleeve')) {
            imageURLSubstring = 'short-sleeve-shirt';
        }

        return {
            name: toUpperCaseSentence(itemString),
            imageURL: `/${imageURLSubstring}.${fileType}`
        };
    });

    return (
        <div className="outfit-suggestion-container">
            <p className="outfit-suggestion-title">Outfit Suggestion</p>
            <OutfitSuggestionGrid>
                { itemObjectArray.map(itemObject => {
                    return <OutfitSuggestionCard key={itemObject.name} itemObject={itemObject}/>
                }) }
            </OutfitSuggestionGrid>
        </div>
    );
}

function OutfitSuggestionGrid( {children} ) {
    return (
        <div className="outfit-suggestion-grid">
            {children}
        </div>
    );
}

function OutfitSuggestionCard( {itemObject} ) {
    return (
        <div className="outfit-suggestion-card">
            <img src={itemObject.imageURL} alt={itemObject.name} />
            <p className="outfit-suggestion-name">{itemObject.name}</p>
        </div>
    );
}