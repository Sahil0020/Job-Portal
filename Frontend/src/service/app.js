import axios from "axios";
const API=axios.create({
    baseURL:"http://localhost:8080/api/v1",
});

//authentication
API.interceptors.request.use((req)=>{
    const token=localStorage.getItem("token");
    if(token){
        req.headers.Authorization=`Bearer ${token}`;
    }
    return req;
})

//login
export const login=(data)=>API.post("/login",data)
export const register=(data)=>API.post("/register",data)

//job
export const addJob=(data)=>API.post("/job",data);
export const getallJob=(data)=>API.get("/job");
export const deleteJob=(jobId)=>API.delete(`/job/${jobId}`,jobId);


//my apply
export const myapply=(uId)=>API.get(`/user/application/${uId}`,uId)
export const displayappliedUser=(jobId)=>API.get(`/jobs/application/${jobId}`,jobId)
export const uploadResume=(data)=>API.post("/jobs/apply",data);

//handle status 
export const acceptCandidate=(aId)=>API.put(`/accept/${aId}`,aId)
export const rejectCandidate=(aId)=>API.put(`/reject/${aId}`,aId)

//user
export const updateUser=(uId,data)=>API.put(`/user/${uId}`,data)
export const getUserbyId=(uId)=>API.get(`/user/${uId}`);


//view&download resume
export const viewResume=(aId)=>API.get(`/user/view/${aId}`,{
    responseType:"blob"
})
export const downloadResume=(aId)=>API.get(`/user/download/${aId}`,{
    responseType:"blob"
})