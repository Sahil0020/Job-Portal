import React from 'react'
import { useEffect,useState } from 'react'
import { Link } from 'react-router-dom'
import { myapply } from '../../service/app'

const Myapply = () => {
  const user=JSON.parse(localStorage.getItem("user"))
  const [myJobs, setmyJobs] = useState([])
  useEffect(()=>{
    const fetchedJobs=async()=>{
      try{
      const res=await myapply(user.userDto.uId);
      let data=res.data.response.data;
      console.log(data);
      setmyJobs(data);
      }catch(error){
        console.log(error);
        
      }
      
    }
    fetchedJobs();
  },[])
  const getStatusColor = (status) => {
  switch (status) {
    case "APPLIED":
      return "bg-blue-100 text-blue-700";
    case "REJECTED":
      return "bg-red-100 text-red-700";
    case "SHORTLISTED":
      return "bg-green-100 text-green-700";
    default:
      return "bg-gray-100 text-gray-700";
  }
};

  return (
    <>
 <div className=" px-4">
  <h1 className="text-2xl font-bold text-center mt-10 mb-6 
     ">
    My Applications
  </h1>
 <Link
  to="/candidatedashboard"
  className="fixed top-4 right-4 px-6 py-2 bg-white text-blue-600 
             border border-blue-500 rounded-lg 
             font-semibold shadow-md 
             hover:bg-blue-50 transition"
>
  Back
</Link>


  {myJobs.length === 0 ? (
    <div className="text-center text-gray-500 text-lg mt-10">
      🚫 You haven’t applied to any jobs yet
    </div>
  ) : (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-2 gap-6">
      {myJobs.map((e) => (
        <div
          key={e.aId}
          className="bg-white rounded-2xl shadow-md p-6 
          border border-blue-500  hover:-translate-y-1 hover:shadow-xl 
          transition-all duration-300"
        >
          <div className="flex justify-between items-start mb-3">
            <h3 className="text-lg font-semibold text-gray-800">
              {e.JobName}
            </h3>

            <span
              className={`text-xs px-3 py-1 rounded-full font-semibold ${getStatusColor(
                e.status
              )}`}
            >
              {e.status}
            </span>
          </div>

          <p className="text-sm text-gray-500 mb-4">
            📅 Applied on: {new Date(e.applyDate).toLocaleDateString()}
          </p>
        </div>
      ))}
    </div>
  )}
</div>

 

    </>
  )
}

export default Myapply