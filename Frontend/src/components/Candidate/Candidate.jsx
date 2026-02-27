import React from 'react'
import { Link } from 'react-router-dom'
import { useState,useEffect } from 'react'
import { getallJob } from '../../service/app'
import Navbar from './Navbar'


const Candidate = () => {
  const [msg, setmsg] = useState("")
  const [isSuccess, setisSuccess] = useState(false)
  const [jobs, setjobs] = useState([])
  useEffect(()=>{
    getallJob().then((res)=>{
      setjobs(res.data.response.data);
      console.log(res.data.response.data);
      
    }).catch(error=>{
  
        console.log(error);
      })
  },[])
  return (
    <>
<div className='flex'>
  <Navbar/>
  </div>
  <div className='grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 p-5 gap-6'>
    {
      jobs.map((job)=>(
        <div key={job.jobId} className='p-4 shadow-md hover:shadow-xl transaction rounded-xl bg-white '>

 <h3 className="text-xl font-bold text-blue-700 mb-2">
        {job.jobTitle}
      </h3>
      <p className="text-gray-600 font-medium mb-2">
        🏢 {job.companyName}
      </p>

      <p className="text-sm text-gray-700 mb-3 line-clamp-2">
        {job.jobDescription}
      </p>

      <div className="text-sm text-gray-600 space-y-1">
        <p>📍 {job.location}</p>
        <p>💼 {job.jobType}</p>
        <p>📊 {job.experienceLevel}</p>
        <p>🛠 {job.skills}</p>
        <p>💰 {job.salaryRange}</p>
      </div>

      {job.postedDate && (
        <p className="text-xs text-gray-400 mt-3">
          Posted on: {job.postedDate}
        </p>
      )}
    <div className='mt-8 flex justify-end gap-4'>          
          <Link to={`/uploadfile/${job.jobId}`} className='px-6 py-2 bg-gradient-to-r from-blue-500 to-sky-700 
                            text-white rounded-lg font-semibold shadow-md 
                            hover:scale-[1.03] transition'>Apply</Link>
             
          </div>
        </div>
      ))
    }


  </div>
</>
  )
}

export default Candidate