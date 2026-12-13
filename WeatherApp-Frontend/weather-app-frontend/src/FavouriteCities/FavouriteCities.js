import React, { useEffect, useState } from "react";
import { getFavouriteCitiesApi } from "../../util/ApiUtil";
import NoFavouriteCityPresent from "./NoFavouriteCityPresent";
import DisplayFavouriteCity from "./DisplayFavouriteCity";
import TokenExpirationPage from "../TokenExpirationPage/TokenExpirationPage"; // Import token expiration handler if available

const FavouriteCities = ({ token }) => {
  const [favouriteCities, setFavouriteCities] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [tokenExpired, setTokenExpired] = useState(false);

  const fetchFavouriteCities = async () => {
    setIsLoading(true);
    const response = await getFavouriteCitiesApi(token);
    if (response.status === 1) {
      setFavouriteCities(response.payLoad);
    } else if (response.payLoad === "Token expired") {
      setTokenExpired(true);
    } else {
      setFavouriteCities([]);
    }
    setIsLoading(false);
  };

  useEffect(() => {
    fetchFavouriteCities();
  }, [token]);

  if (tokenExpired) {
    return <TokenExpirationPage />;
  }

  return (
    <div className="container mx-auto p-4">
      <h1 className="text-2xl font-bold text-gray-700 mb-4">Favourite Cities</h1>
      {isLoading ? (
        <div className="flex items-center justify-center h-32">
          <p className="text-gray-500">Loading...</p>
        </div>
      ) : favouriteCities.length === 0 ? (
        <NoFavouriteCityPresent />
      ) : (
        <div>
          {favouriteCities.map((city) => (
            <DisplayFavouriteCity
              key={city.id}
              cityData={city}
              token={token}
              loadOnDelete={true}
            />
          ))}
        </div>
      )}
    </div>
  );
};

export default FavouriteCities;
