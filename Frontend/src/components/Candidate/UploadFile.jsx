import React from 'react'
import { useState } from 'react'
import { Link } from 'react-router-dom'
import { useNavigate } from 'react-router-dom'
import { uploadResume } from '../../service/app'
import { useParams } from 'react-router-dom'
const UploadFile = () => {
    const [file, setfile] = useState("")
    const [msg, setmsg] = useState("")
    const [isSuccess, setisSuccess] = useState(false)
    const navigate=useNavigate();
    const { jobId } = useParams();

    const handleSubmit=async(e)=>{
      e.preventDefault();
      if(!file){
       
        setmsg("please select the resume!!")
        return;
      }
      const user = JSON.parse(localStorage.getItem("user"));
      const job = JSON.parse(localStorage.getItem("job"));
      console.log(`seeker user${user.userDto}`);
      console.log(job);
      
      const userId=user.userDto.uId
      console.log(userId);
      
      
      const formData=new FormData();
      formData.append("file",file);
      formData.append("uId",userId);
      formData.append("jobId",jobId);
      try{
        
 await uploadResume(
          formData
        )
        setmsg("Resume uploaded successfully ✅")
        setisSuccess(true)
        setTimeout(() => {
          navigate("/candidatedashboard");
        }, 1000);
      }catch(error){
              setmsg(error.response?.data?.message || "Resume not Uploaded")

      }
   
    }
  return (
    <>
    <div className="bg-[#ADD8E6] w-screen h-screen flex item-center justify-center">
      <div className="w-full max-w-lg h-90 bg-white/70 backdrop-blur-xl rounded-2xl shadow-2xl p-8 mt-30">
 <h1 className="text-3xl font-bold text-center">
          Upload Resume
        </h1>
        <form action="" className=' space-y-4' onSubmit={handleSubmit}>
            <div className='mt-5'>
            <label className="text-sm font-medium text-md ml-2 mt-2 text-gray-700">resume</label>
            <input
              type="file"
              placeholder="Enter your password"  onChange={(e)=>setfile(e.target.files[0])}
              className="w-full mt-1 px-4 py-2  h-10 rounded-lg bg-white text-gray-800 outline-none focus:ring-1 focus:ring-blue-300"
            />
          </div>
       
  {msg && (<p className={`text-center pt-2
   ${isSuccess?"text-green-500":"text-red-500"}
   `}>
   
   {msg}
   </p>)}
<div className='mt-20 flex justify-end gap-4'>          
  <button className="px-6 py-2 bg-gradient-to-r from-blue-500 to-blue-700 
               text-white rounded-lg font-semibold shadow-md 
               hover:scale-[1.03] transition" type='submit'>
                Upload
          </button>
                 
          <Link to="/candidatedashboard" className='px-6 py-2 bg-white text-blue-600 
               border border-blue-500 rounded-lg 
               font-semibold shadow-md 
               hover:bg-blue-50 transition'>Back</Link>
          </div>  
        </form>
      </div>
      </div>
    </>
  )
}

export default UploadFile