import React from "react";

const NoFavouriteCityPresent = () => {
  return (
    <div className="flex flex-col items-center justify-center h-64 text-gray-500">
      <svg
        className="w-20 h-20 mb-4 text-gray-400"
        xmlns="http://www.w3.org/2000/svg"
        viewBox="0 0 24 24"
        fill="currentColor"
      >
        <path d="M3 3h18v18H3V3zm16 16V5H5v14h14zm-7-3.5c1.38 0 2.5-1.12 2.5-2.5s-1.12-2.5-2.5-2.5S9.5 11.12 9.5 12.5s1.12 2.5 2.5 2.5z" />
      </svg>
      <p className="text-lg">No favourite cities added yet!</p>
      <p className="text-sm">Add some cities to keep track of the weather.</p>
    </div>
  );
};

export default NoFavouriteCityPresent;
