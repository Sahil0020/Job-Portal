import React from 'react'
import { Link } from 'react-router-dom'
import { useState,useEffect } from 'react'
import { acceptCandidate, displayappliedUser, rejectCandidate } from '../../service/app'
import { useParams } from 'react-router-dom'


const ViewApplicant = () => {
    const [viewApplicants, setviewApplicants] = useState([])
 const { jobId } = useParams();
      useEffect(()=>{
        const fetchedapplicant=async()=>{
          try{
          const res=await displayappliedUser(jobId);
          let data=res.data.response.data;
          console.log(data);
          setviewApplicants(data);
          }catch(error){
            console.log(error);
            
          }
          
        }
        fetchedapplicant();
      },[jobId])

      const handleAccept=async(aId)=>{
        try{

          const res=await acceptCandidate(aId);
          const updatecandidate=res.data.response.data;
          console.log(updatecandidate);
          setviewApplicants((prev)=>
          prev.map((status)=>
          status.aId===updatecandidate.aId?updatecandidate:status))
           
        }catch(error){
          console.log(error);
          
        }

      }
      const handleReject=async(aId)=>{
        try{

          const res=await rejectCandidate(aId);
          const updatecandidate=res.data.response.data;
          console.log(updatecandidate);
          setviewApplicants((prev)=>
          prev.map((status)=>
          status.aId===updatecandidate.aId?updatecandidate:status))
           
        }catch(error){
          console.log(error);
          
        }

      }
  return (
    <>
    <div className="mt-20 px-4">
     <Link
      to="/recuriterdashboard"
      className=" top-0 right-4 fixed px-6 py-2 bg-white text-blue-600 
                 border border-blue-500 rounded-lg 
                 font-semibold shadow-md 
                 hover:bg-blue-50 transition"
    >
      Back
    </Link>
    
    
      {viewApplicants.length === 0 ? (
        <div className="text-center text-gray-500 text-lg mt-10">
          🚫 NO applicant apply this job.
        </div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-1 lg:grid-cols-1 gap-6">
          {viewApplicants.map((e) => (
            <div
              key={e.aId}
              className="bg-white rounded-2xl shadow-md p-6 
              border border-blue-500  hover:-translate-y-1 hover:shadow-xl 
              transition-all duration-300 flex justify-between items-center"
            >
              <div className="mb-3">
                <h3 className="text-lg font-semibold text-gray-800">
                  {e.userName}
                </h3>
    
                <span>
                  {e.status}
                </span>
              <p className="text-sm text-gray-500 mb-4">
                📅 Applied on: {new Date(e.applyDate).toLocaleDateString()}
              </p>
              <a   href={`http://localhost:8080/api/v1/user/view/${e.aId}`}

  className="text-blue-600 hover:underline mr-4">view resume</a>
              <a  href={`http://localhost:8080/api/v1/user/download/${e.aId}`}
              
  className="text-blue-600 hover:underline mr-4">Download resume</a>
               </div>
              <div className='flex gap-10'>

            
  <button
      className={` px-6 py-2 bg-white text-green-600 
                 border border-green-500 rounded-lg 
                 font-semibold shadow-md 
                 hover:bg-green-50 transition
                 ${
                   e.status !== "APPLIED" ? "opacity-50 cursor-not-allowed" : ""
                  }`}
                  onClick={()=>handleAccept(e.aId)}
                  disabled={e.status !== "APPLIED"}
    >
      ACCEPT
    </button>
  <button
      className={` px-6 py-2 bg-white text-red-600 
                 border border-red-500 rounded-lg 
                 font-semibold shadow-md 
                 hover:bg-red-50 transition   ${
                   e.status !== "APPLIED" ? "opacity-50 cursor-not-allowed" : ""
                  }`}
                 onClick={()=>handleReject(e.aId)}
                                   disabled={e.status !== "APPLIED"}

    >
      REJECT
    </button>
      </div>
             

            </div>
          ))}
        </div>
      )}
    </div>
    
     
    

    </>
  )
}

export default ViewApplicant