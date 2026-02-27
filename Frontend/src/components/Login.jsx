import React from 'react'
import { useState } from 'react';
import { Link } from 'react-router-dom';
import { BrowserRouter } from "react-router-dom";
import { useNavigate } from 'react-router-dom';
import { login } from '../service/app';
import {jwtDecode} from "jwt-decode";


const Login = () => {
      const [role, setRole] = useState("candidate");
      const [email, setemail] = useState("")
      const [password, setpassword] = useState("")
      const [msg, setmsg] = useState("")
      const [isSuccess, setisSuccess] = useState(false)
      const navigate=useNavigate();
      const handleLogin=async(e)=>{
        e.preventDefault();
          if(!email||!password){
          setmsg("Please fill the fields first")
          return;
        }
        try{
          const res=await login({email,password})
          
          localStorage.setItem("token",res.data.response.data.token);
          const token=res.data.response.data.token;
          console.log(token);
          const decode=jwtDecode(token);
          console.log(decode.role);
          
          
          
          console.log(res);
          const user=res.data.response.data;
          console.log(res);
          localStorage.setItem("user",JSON.stringify(user))
          
          const role=user.role
          console.log(role);
          
            setmsg("Login successfully");
            setisSuccess(true)
             
            setTimeout(() => {
                if(decode.role==="SEEKER"){
              navigate("/candidatedashboard")  
            }else if(decode.role==="RECRUITER"){
              navigate("/recuriterdashboard") 
            }else{
              setmsg("unkown email")
              setisSuccess(false)
            }
            }, 1000);

        }catch(error){
          setmsg("Invalid Credential")
          
        }
      }
    

  return (
    <>
     <div className="bg-[#ADD8E6] w-screen h-screen flex item-center justify-center">
      <div className="w-full max-w-sm h-105 bg-white/70 backdrop-blur-xl rounded-2xl shadow-2xl p-8 mt-30">
 <h1 className="text-3xl font-bold text-center">
          Job<span className="text-yellow-300">Connect</span>
        </h1>
           <p className="text-center text-lg mt-1 mb-2 opacity-90">
          Find your dream job today 🚀
        </p>
        <form action="" className=' space-y-4' onSubmit={handleLogin} >
           <div>
            <label className="text-sm font-medium text-md ml-2 mt-2 text-gray-700">Email</label>
            <input
              type="email"
              placeholder="Enter your email" value={email} onChange={(e)=>setemail(e.target.value)}
              className="w-full mt-1 px-4 py-2 rounded-lg bg-white text-gray-800 outline-none focus:ring-1 focus:ring-blue-300"
            required/>
          </div>
      <div>
            <label className="text-sm font-medium text-md ml-2 mt-2 text-gray-700">Password</label>
            <input
              type="password"
              placeholder="Enter your password" value={password} onChange={(e)=>setpassword(e.target.value)}
              className="w-full mt-1 px-4 py-2 rounded-lg bg-white text-gray-800 outline-none focus:ring-1 focus:ring-blue-300"
            required/>
          </div>
       
<button
            type="submit"
            className="w-full bg-yellow-300 text-gray-800 py-2 rounded-xl font-bold text-lg hover:bg-yellow-400 transition"
          >Login
            </button>      
            
           {msg && (<p className={`text-center pt-2
            ${isSuccess?"text-green-500":"text-red-500"}
            `}>
            
            {msg}
            </p>)}
<p className="mt-4 text-center text-sm text-gray-600">
  Don’t have an account?
  <Link to="/register" className="ml-1 text-sky-500 font-medium hover:underline cursor-pointer" >
    Sign Up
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

export default Login