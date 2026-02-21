const BASE_URL = "http://localhost:8084";

function fetchJobs() {
    return fetch(BASE_URL + "/jobs")
        .then(res => res.json());
}