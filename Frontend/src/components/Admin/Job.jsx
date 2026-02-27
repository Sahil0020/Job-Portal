import React from 'react'
import { useState } from 'react'
import { addJob } from '../../service/app'
import { useNavigate } from 'react-router-dom'
import { Link } from 'react-router-dom'

const Job = () => {
  const [jobtitle, setjobtitle] = useState("")
  const [jobdescription, setjobdescription] = useState("")
  const [company, setcompany] = useState("")
  const [location, setlocation] = useState("")
  const [jobtype, setjobtype] = useState("")
  const [expreienceLevel, setexpreienceLevel] = useState("")
  const [skills, setskills] = useState("")
  const [salary, setsalary] = useState("")
  const [msg, setmsg] = useState("")
  const [isSuccess, setIsSuccess] = useState(false)
  const navigate=useNavigate();

  const handleCreate=async(e)=>{
    e.preventDefault();
    if(!company||!jobtitle||!location||!skills){
      setmsg("fill the fields first")
      return;
    }
    if (!jobtype) {
  setmsg("Please select Job Type");
  return;
}
if (!expreienceLevel) {
  setmsg("Please select Experience Level");
  return;
}

    
    try{
    const res=await addJob({
      companyName:company,
      experienceLevel: expreienceLevel,
      jobDescription:jobdescription,
      jobTitle:jobtitle,
      jobType:jobtype,
      location,
      salaryRange:salary,
      skills
    })
    const job=res.data.response.data;
    console.log(job);
    
    localStorage.setItem("job",JSON.stringify(job))
    setmsg("Job created Successfully")
    setIsSuccess(true)
    setTimeout(() => {
        navigate("/recuriterdashboard")

      }, 2000);
  }catch(error){
          setmsg(error.response?.data?.message || "Job not created")

  }

  }
  return (
    <>
  
      <div className="min-h-screen bg-gradient-to-br from-blue-50 via-blue-100 to-blue-200 py-10">

        <h2 className="text-center font-bold text-4xl pt-10 text-blue-800 tracking-wide">
          Create Job
        </h2>

        <form className="bg-white w-[900px] p-8 mt-8 rounded-2xl shadow-xl mx-auto border border-blue-100 hover:shadow-2xl transition" onSubmit={handleCreate}>

          <div className="grid grid-cols-2 gap-6">
            <div>
              <label className="text-sm font-semibold text-blue-700">Job Title</label>
              <input
                type="text"
                placeholder="Job title"
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none"
                onChange={(e) => setjobtitle(e.target.value)}
              />
            </div>

            <div>
              <label className="text-sm font-semibold text-blue-700">Job Description</label>
              <input
                type="text"
                placeholder="Job description"
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none"
                onChange={(e) => setjobdescription(e.target.value)}
              />
            </div>
          </div>

          <div className="grid grid-cols-2 gap-6 mt-4">
            <div>
              <label className="text-sm font-semibold text-blue-700">Company Name</label>
              <input
                type="text"
                placeholder="Company name"
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none"
                onChange={(e) => setcompany(e.target.value)}
              />
            </div>

            <div>
              <label className="text-sm font-semibold text-blue-700">Location</label>
              <input
                type="text"
                placeholder="Location"
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none"
                onChange={(e) => setlocation(e.target.value)}
              />
            </div>
          </div>

          <div className="grid grid-cols-2 gap-6 mt-4">
            <div>
              <label className="text-sm font-semibold text-blue-700">Job Type</label>
              <select value={jobtype}
                onChange={(e) => setjobtype(e.target.value)}
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400"
              >
                  <option value="" disabled>
    Select Job Type
  </option>
                <option value="FULL_TIME">Full Time</option>
                <option value="PART_TIME">Part Time</option>
                <option value="INTERNSHIP">Internship</option>
              </select>
            </div>

            <div>
              <label className="text-sm font-semibold text-blue-700">Experience Level</label>
              <select value={expreienceLevel}
                onChange={(e) => setexpreienceLevel(e.target.value)}
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400"
              >
                  <option value="" disabled>
    Select Experincce Level
  </option>
                <option value="FRESHER">Fresher</option>
                <option value="MID">Mid</option>
                <option value="SENIOR">Senior</option>
              </select>
            </div>
          </div>

          <div className="grid grid-cols-2 gap-6 mt-4">
            <div>
              <label className="text-sm font-semibold text-blue-700">Skills</label>
              <input
                type="text"
                placeholder="React, Java, SQL"
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none"
                onChange={(e) => setskills(e.target.value)}
              />
            </div>

            <div>
              <label className="text-sm font-semibold text-blue-700">Salary Range</label>
              <input
                type="text"
                placeholder="₹5–10 LPA"
                className="mt-1 p-2 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none"
                onChange={(e) => setsalary(e.target.value)}
              />
            </div>
          </div>

          {msg && (
            <p className={`text-center pt-4 font-medium ${isSuccess ? "text-green-600" : "text-red-500"}`}>
              {msg}
            </p>
          )}

<div className='mt-8 flex justify-end gap-4'>          
  <button className="px-6 py-2 bg-gradient-to-r from-blue-500 to-blue-700 
               text-white rounded-lg font-semibold shadow-md 
               hover:scale-[1.03] transition">
            Create Job
          </button>
          <Link to="/recuriterdashboard" className='px-6 py-2 bg-white text-blue-600 
               border border-blue-500 rounded-lg 
               font-semibold shadow-md 
               hover:bg-blue-50 transition'>Back</Link>
          </div>

        </form>
      </div>
    </>
  )
}

export default Job