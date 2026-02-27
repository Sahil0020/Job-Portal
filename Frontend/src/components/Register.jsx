import React from 'react'
import { useState } from 'react'
import { Link } from 'react-router-dom'
import { register } from '../service/app'

const Register = () => {
       const [email, setemail] = useState("")
       const [password, setpassword] = useState("")
       const [fullName, setfullName] = useState("")
       const [role, setrole] = useState("SEEKER")
        const [msg, setmsg] = useState("")
        const [isSuccess, setisSuccess] = useState(false)
        const handleRegister=async(e)=>{
          e.preventDefault();
          if(!fullName||!email||!password){
          setmsg("Please fill the fields first")
          return;
        }
          try {
            const res=await register({
              fullName,email,password,role});
            const user=res.data.response.data;
            console.log(user);  
            setmsg("Register successfully");
            setisSuccess(true)
          } catch (error) {
            console.log(error);
            
          }
        }
  return (
    <>
    <div className="bg-[#ADD8E6] w-screen h-screen flex item-center justify-center">
      <div className="w-full max-w-md h-150 bg-white/70 backdrop-blur-xl rounded-2xl shadow-2xl p-8 mt-30">
 <h1 className="text-3xl font-bold text-center">
          Create <span className="text-yellow-300">Account</span>
        </h1>
        
        <form action="" className='mt-5 space-y-4' onSubmit={handleRegister} >
           <div>
            <label className="text-sm font-medium text-md ml-2 mt-5 text-gray-700">Full Name</label>
            <input
              type="text"
              placeholder="Enter full Name"  onChange={(e)=>setfullName(e.target.value)}
              className="w-full mt-1 px-4 py-2 rounded-lg bg-white text-gray-800 outline-none focus:ring-1 focus:ring-blue-300"
            required/>
          </div>
          
           <div>
            <label className="text-sm font-medium text-md ml-2 mt-5 text-gray-700">Email</label>
            <input
              type="email"
              placeholder="Enter your email"  onChange={(e)=>setemail(e.target.value)}
              className="w-full mt-1 px-4 py-2 rounded-lg bg-white text-gray-800 outline-none focus:ring-1 focus:ring-blue-300"
           required />
          </div>
      <div>
            <label className="text-sm font-medium text-md ml-2 mt-5 text-gray-700">Password</label>
            <input
              type="password"
              placeholder="Enter your password"  onChange={(e)=>setpassword(e.target.value)}
              className="w-full mt-1 px-4 py-2 rounded-lg bg-white text-gray-800 outline-none focus:ring-1 focus:ring-blue-300"
           required />
          </div>
     <div className="mb-4">
  <label className="ml-2 text-sm font-medium text-gray-700 mb-1">
    Role
  </label>

  <select
    className="w-full h-8 rounded-md border border-gray-300 bg-white px-3 text-gray-700 
               focus:outline-none focus:ring-1 focus:ring-sky-400 
               cursor-pointer" onChange={(e)=>setrole(e.target.value)}>
    <option value="SEEKER">Job Seeker</option>
    <option value="RECRUITER">Recruiter</option>
  </select>
</div>
     
<button
            type="submit"
            className="w-full bg-yellow-300 text-gray-800 py-2 rounded-xl font-bold text-lg hover:bg-yellow-400 transition"
          >Sign Up
            </button>      
            
           {msg && (<p className={`text-center pt-2
            ${isSuccess?"text-green-500":"text-red-500"}
            `}>
            
            {msg}
            </p>)}
<p className="mt-4 text-center text-sm text-gray-600">
  Already have an account?
  <Link to="/" className="ml-1 text-sky-500 font-medium hover:underline cursor-pointer" >
    Login
  </Link>
</p>            
              <br />
<br />


        </form>
      </div>
      </div>
    </>
  )
}

export default Register