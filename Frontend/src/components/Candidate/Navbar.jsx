import React from 'react'
import { Link } from 'react-router-dom';

const Navbar = () => {
  const user = JSON.parse(localStorage.getItem("user"));
    console.log(user);


  const logout = () => {
      localStorage.removeItem("user");
      localStorage.removeItem("token");

    if (!window.confirm("Are you sure you want to Logout 🙄?")) return;
    window.location.href = "/";
  };

  return (
    <>
      <div className="flex w-full justify-between items-center 
                      bg-gradient-to-r from-blue-600 via-sky-500 to-cyan-600
                      h-16 px-10 shadow-lg">

        <p className="text-white font-semibold tracking-wide text-lg">
          Welcome, <span className="font-bold">{user.userDto.fullName}</span>
        </p>

        <div className="flex items-center gap-8">

<Link
            to="/myapply"
            className="text-white font-semibold tracking-wide 
                       hover:text-yellow-300 transition "
          >
            My apply
          </Link>
<Link
            to={`/Userprofile/${user.userDto.uId}`}
            className="text-white font-semibold tracking-wide 
                       hover:text-yellow-300 transition "
          >
            Profile
          </Link>
          <button
            onClick={logout}
            className="px-4 py-2  text-white 
                       rounded-lg
                       hover:bg-white/30 shadow-md 
                       transition font-semibold"
          >
            Logout
          </button>
        </div>
      </div>
    </>
  );
};

export default Navbar;
