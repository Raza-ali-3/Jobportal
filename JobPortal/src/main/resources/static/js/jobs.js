// Store all jobs globally
let allJobs = [];

// Load jobs when page loads
document.addEventListener("DOMContentLoaded", function () {
    fetch("http://localhost:8084/jobs")
        .then(response => response.json())
        .then(data => {
            console.log("Jobs fetched:", data); // Debug line
            allJobs = data;
            displayJobs(allJobs.slice(0, 10)); // show first 10 jobs
        })
        .catch(error => {
            console.error("Error fetching jobs:", error);
        });
});


// Display jobs in boxes
function displayJobs(jobs) {
    const container = document.getElementById("jobsContainer");

    if (!container) return;

    container.innerHTML = "";

    if (jobs.length === 0) {
        container.innerHTML = "<h3 style='text-align:center;'>No jobs found</h3>";
        return;
    }

    jobs.forEach(job => {
        container.innerHTML += `
            <div class="job-card">
                <h3>${job.jobTitle}</h3>
                <p><strong>Company:</strong> ${job.companyName}</p>
                <p><strong>Location:</strong> ${job.location}</p>
                <p><strong>Salary:</strong> ₹ ${job.maxSalary}</p>
                <p><strong>Experience:</strong> ${job.maxExperience} years</p>
                <button onclick="viewJob(${job.jobId})">View Details</button>
            </div>
        `;
    });
}


// Search function
function searchJobs() {
    const keyword = document.getElementById("searchInput").value.toLowerCase();

    const filteredJobs = allJobs.filter(job =>
        job.jobTitle.toLowerCase().includes(keyword) ||
        job.companyName.toLowerCase().includes(keyword) ||
        job.location.toLowerCase().includes(keyword)
    );

    displayJobs(filteredJobs);
}


// Redirect to job details page
function viewJob(id) {
    window.location.href = "job-details.html?id=" + id;
}