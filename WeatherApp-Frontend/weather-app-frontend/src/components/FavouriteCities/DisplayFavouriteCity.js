import React from "react";
import { TbWorldLatitude, TbWorldLongitude } from "react-icons/tb";
import { AiFillDelete } from "react-icons/ai";

const DisplayFavouriteCity = ({ cityData, loadOnDelete, handleDelete }) => {
  return (
    <div className="bg-white/40 backdrop-blur-sm p-4 m-2 rounded-md shadow-md w-full sm:w-[300px] flex flex-col justify-between">
      <div className="mb-4">
        <h3 className="text-xl font-bold">
          {cityData.city.name}, {cityData.city.country.countryCode}
        </h3>
        <p className="text-sm text-gray-700">
          Latitude:{" "}
          <span className="inline-flex items-center">
            <TbWorldLatitude className="mr-1" />
            {cityData.city.latitude}
          </span>
        </p>
        <p className="text-sm text-gray-700">
          Longitude:{" "}
          <span className="inline-flex items-center">
            <TbWorldLongitude className="mr-1" />
            {cityData.city.longitude}
          </span>
        </p>
        <p className="text-sm text-gray-500">
          Last Updated: {cityData.createdOn}
        </p>
      </div>
      {loadOnDelete && (
        <button
          onClick={() => handleDelete(cityData.favouriteCityId)}
          className="inline-flex items-center justify-center bg-red-600 text-white rounded p-2 hover:bg-red-800"
        >
          <AiFillDelete className="mr-1" />
          Delete
        </button>
      )}
    </div>
  );
};
export default DisplayFavouriteCity;
