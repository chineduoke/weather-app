import React, { useContext, useState, useEffect, useCallback } from "react";
import {
  getFavouriteCitiesApi,
  deleteFavouriteCityApi,
} from "../../util/ApiUtil";
import LoadingIndicator from "../LoadingIndicator/LoadingIndicator";
import NoFavouriteCityPresent from "./NoFavouriteCityPresent";
import DisplayFavouriteCity from "./DisplayFavouriteCity";
import TokenExpirationPage from "../TokenExpirationPage/TokenExpirationPage";
import { AppContext } from "../../Context/applicationContext";

const FavouriteCities = () => {
  const appContext = useContext(AppContext);
  const { getSession } = appContext;
  const userData = getSession();
  const token = userData?.token;

  const [favouriteCities, setFavouriteCities] = useState([]);
  const [loading, setLoading] = useState(true);
  const [tokenExpired, setTokenExpired] = useState(false);

  const fetchFavouriteCities = async () => {
    setLoading(true);
    const response = await getFavouriteCitiesApi(token); // Updated: fetching favourite cities
    if (response.status === 1) {
      setFavouriteCities(response.payLoad.favouriteCities || []);
    } else if (response.payLoad.toLowerCase().includes("expired")) {
      setTokenExpired(true);
    }
    setLoading(false);
  };

  const handleDelete = async (favouriteCityId) => {
    const response = await deleteFavouriteCityApi(token, favouriteCityId); // Updated: delete a favourite city
    if (response.status === 1) {
      fetchFavouriteCities();
    }
  };

  useEffect(() => {
    fetchFavouriteCities(); // Updated: fetching favourite cities on mount
  }, []);

  if (loading) return <LoadingIndicator />;
  if (tokenExpired) return <TokenExpirationPage />;
  if (favouriteCities.length === 0) return <NoFavouriteCityPresent />;

  return (
    <div className="flex flex-wrap justify-center p-4 gap-4">
      {favouriteCities.map((city) => (
        <DisplayFavouriteCity
          key={city.favouriteCityId}
          cityData={city}
          loadOnDelete={true}
          handleDelete={handleDelete}
        />
      ))}
    </div>
  );
};
export default FavouriteCities;
