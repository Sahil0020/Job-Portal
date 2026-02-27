import React from 'react'
import { useState,useEffect } from 'react'
import { Link, useParams } from 'react-router-dom'
import { getUserbyId, updateUser } from '../../service/app';

const UserProfile = () => {
  const {uId}=useParams();
  const [fullName, setfullName] = useState("")
  const [email, setemail] = useState("")
  const [phone, setphone] = useState("")
  const [Experience, setExperience] = useState("")
  const [skills, setskills] = useState("")
  const [msg, setmsg] = useState("")
  const [isSuccess, setisSuccess] = useState(false)
  useEffect(()=>{
    getUserbyId(uId).then((res)=>{
      const User=res.data.response.data;
      setemail(User.email)
      setfullName(User.fullName)
      setExperience(User.Experience)
      setphone(User.phone)
      setskills(User.skills)
    }
    )
  },[])

  const handleUpdate=async(e)=>{
    e.preventDefault();
    const payload={
      fullName,
      email,
      phone,
      Experience,
      skills
    }
    try{

      const res=await updateUser(uId,payload)
      setmsg("profile updated successfully")
      setisSuccess(true)
    }catch(error)
    {
      console.log(error);
      
    }
  }
  return (
    <>
    <div className="min-h-screen bg-gradient-to-br from-blue-50 via-blue-100 to-blue-200 py-10">
        <h3 className="text-center font-bold text-4xl pt-10 text-blue-800 tracking-wide">Profile</h3>
        <form action="" className="bg-white w-180 h-120 p-8 mt-8 rounded-2xl shadow-xl mx-auto border border-blue-100 hover:shadow-2xl transition" onSubmit={handleUpdate}>
            <label  className='text-sm font-semibold text-blue-700'>Full Name</label>
            <input value={fullName} type="text" onChange={(e)=>setfullName(e.target.value)} className='mt-1 p-1.5 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none'/>
            <label className='text-sm font-semibold text-blue-700'>Email</label>
            <input value={email} type="email" onChange={(e)=>setemail(e.target.value)} className='mt-1 p-1.5 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none' />
            <label className='text-sm font-semibold text-blue-700'>Skills</label>
            <input type="text" value={skills} placeholder="React,Java,C#"onChange={(e)=>setskills(e.target.value)} className='mt-1 p-1.5 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none'/>
            <label className='text-sm font-semibold text-blue-700'>Experience</label>
            <input type="text" value={Experience} placeholder='fresher,experience..' onChange={(e)=>setExperience(e.target.value)} className='mt-1 p-1.5 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none'/>
            <label className='text-sm font-semibold text-blue-700'>Phone no.</label>
            <input type="text" value={phone} placeholder='phone number' onChange={(e)=>setphone(e.target.value)} className='mt-1 p-1.5 w-full border border-gray-300 rounded-md focus:ring-1 focus:ring-blue-400 focus:outline-none'/>
               {msg && (
            <p className={`text-center pt-4 font-medium ${isSuccess ? "text-green-600" : "text-red-500"}`}>
              {msg}
            </p>
          )}
        <div className='mt-8 flex justify-end gap-4'>          
          <button className="px-6 py-2 bg-gradient-to-r from-blue-500 to-blue-700 
                       text-white rounded-lg font-semibold shadow-md 
                       hover:scale-[1.03] transition">
                    Update
                  </button>
                  <Link to="/candidatedashboard" className='px-6 py-2 bg-white text-blue-600 
                       border border-blue-500 rounded-lg 
                       font-semibold shadow-md 
                       hover:bg-blue-50 transition'>Back</Link>
                  </div>
        </form>
    </div>
    </>
  )
}

export default UserProfile