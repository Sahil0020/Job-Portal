import React from 'react'
import Navbar from './Navbar'
import { useEffect,useState } from 'react'
import { deleteJob, getallJob } from '../../service/app'
import { Link, useParams } from 'react-router-dom'

const RecuriterDashboard = () => {
const [msg, setmsg] = useState("")
const [isSuccess, setisSuccess] = useState(false)
const [jobs, setjobs] = useState([])
const {jobId}=useParams();
useEffect(()=>{
  getallJob().then((res)=>{
    setjobs(res.data.response.data);
    console.log(res.data.response.data);
    
  }).catch(error=>{

      console.log(error);
    })
},[jobId])

const handleDelete=async(jobId)=>{
 if (!window.confirm("Are you sure you want to delete this Job?")) return;

  try {
    await deleteJob(jobId);
    setjobs(prev=>
      prev.filter(job=>job.jobId!==jobId)
    )
    setmsg("Job deleted Successfully")
    setisSuccess(true);
  } catch (error) {
        setmsg("Delete failed");
    
  }
}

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
    <div className='mt-8 flex justify-between gap-4'>          
          <Link to={`/viewapplicant/${job.jobId}`} className='px-6 py-2 bg-white text-blue-600 
               border border-blue-500 rounded-lg 
               font-semibold shadow-md 
               hover:bg-blue-50 transition'>Applicent</Link>
               <button className="px-6 py-2 bg-gradient-to-r from-red-500 to-red-700 
                            text-white rounded-lg font-semibold shadow-md 
                            hover:scale-[1.03] transition cursor-pointer" onClick={()=>{handleDelete(job.jobId)}}>
                         Delete
                       </button>
          </div>
        </div>
      ))
    }


  </div>
</> 
 )
}

export default RecuriterDashboard