import React from "react";
import { deleteFavouriteCityApi } from "../../util/ApiUtil";
import { FiTrash2, FiMapPin } from "react-icons/fi";

const DisplayFavouriteCity = ({ cityData, token, loadOnDelete }) => {
  const { cityName, latitude, longitude, lastUpdated } = cityData;

  const handleDelete = async () => {
    if (loadOnDelete) {
      const response = await deleteFavouriteCityApi(token, cityData.id);
      if (response.status === 1) {
        alert("City deleted successfully");
        // Add any refresh logic here if necessary
      } else {
        alert("Failed to delete the city");
      }
    }
  };

  return (
    <div className="flex items-center justify-between border p-4 rounded-lg shadow-md bg-white mb-4">
      <div>
        <h2 className="text-xl font-semibold text-gray-700">{cityName}</h2>
        <div className="flex items-center text-gray-500">
          <FiMapPin className="mr-1" />
          <p>
            Latitude: {latitude} | Longitude: {longitude}
          </p>
        </div>
        <p className="text-sm text-gray-400">Last Updated: {lastUpdated}</p>
      </div>
      {loadOnDelete && (
        <button
          onClick={handleDelete}
          className="text-red-500 hover:text-red-700 focus:outline-none"
        >
          <FiTrash2 size={20} />
        </button>
      )}
    </div>
  );
};

export default DisplayFavouriteCity;
