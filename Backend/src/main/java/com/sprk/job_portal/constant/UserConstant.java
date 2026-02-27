package com.sprk.job_portal.constant;

public class UserConstant {
    public static final int INSERT_STATUS=201;
    public static final int SUCCESS_STATUS=200;
    public static final int BAD_REQUEST_STATUS=400;

    //email
    public static final String EMAIL_ALREADY_TAKEN="Email: %s already taken. Please try new email";
    public static final String EMAIL_INVALID = "Invalid Email, Please Enter Email Properly!";
    public static final String EMAIL_EXISTS = "Email exists, Please try new email or login";
    public static final String LOGIN_SUCCESSFULLY = "Login Successfully";
    public static final String REGISTER = "Register Successfully";
    //password
    public static final String PASSWORD_INVALID = "Invalid Password, Please Enter Password Properly!";


    //job
    public static final String JOB_CRATED_SUCCESSFULLY = "Job Created Successfully";
    public static final String JOB_ID_INVALID = "Invalid Job Id, Please Enter Id Properly!";
    public static final String JOB_FETCHED_SUCCESSFULLY = "Job Fetch successfully Successfully";
    public static final String JOB_DELETED_SUCCESSFULLY = "Job deleted Successfully";
    public static final String JOB_NOT_FOUND = "Job not found";

    //user
    public static final String USER_NOT_FOUND = "User not found";
    public static final String USER_INVALID_USERID = "Invalid User Id, Please Enter Id Properly!";
    public static final String RESUME_UPLOADED_SUCCESSFULLY = "Resume Uploaded Successfully";
    public static final String USER_UPDATED_SUCCESSFULLY = "User Info updated Successfully";
    public static final String ALL_USERS_FETCHED_SUCCESSFULLY = "Candidate fetched Successfully";
    public static final String USERS_FETCHED_SUCCESSFULLY = "Candidate fetched Successfully";
    public static final String ALL_JOB_FETCHED_SUCCESSFULLY = "Jobs fetched Successfully";
    public static final String USER_HIRED_SUCCESSFULLY = "User hired Successfully";
    public static final String USER_REJECTED_SUCCESSFULLY = "User Rejected Successfully";

}
