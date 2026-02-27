import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import {BrowserRouter as Router, Routes,Route } from 'react-router-dom'
import Register from './components/Register'
import Login from './components/Login'
import RecuriterDashboard from './components/Admin/RecuriterDashboard'
import Candidate from './components/Candidate/candidate'
import Job from './components/Admin/Job'
import UploadFile from './components/Candidate/UploadFile'
import Myapply from './components/Candidate/Myapply'
import ViewApplicant from './components/Admin/ViewApplicant'
import Profile from './components/Admin/Profile'
import UserProfile from './components/Candidate/UserProfile'

function App() {

  return (
    <>
      <Router>
        <Routes>
          <Route path='/' element={<Login/>}/> 

          <Route path='/login' element={<Login/>}/> 
          <Route path='/register' element={<Register/>}/> 
          <Route path='/candidatedashboard' element={<Candidate/>}/> 
          <Route path='/recuriterdashboard' element={<RecuriterDashboard/>}/> 
          <Route path='/job' element={<Job/>}/>
          <Route path='/uploadfile/:jobId' element={<UploadFile/>}/>
          <Route path='/myapply' element={<Myapply/>}/>
          <Route path='/viewapplicant/:jobId' element={<ViewApplicant/>}/>
          <Route path='/profile/:uId' element={<Profile/>}/>
          <Route path='/Userprofile/:uId' element={<UserProfile/>}/>





        </Routes>
      </Router>
    </>
  )
}

export default App
