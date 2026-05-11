import React, { useState } from 'react';

const LandingPage = () => {
    // State to hold what the user is searching for
    const [searchTerm, setSearchTerm] = useState("");

    return (
        <div className="container mt-5">
            {/* Main Heading based on your project goals */}
            <div className="text-center mb-5">
                <h1 className="display-4 fw-bold">Find Your Next Home in Kenya</h1>
                <p className="lead text-muted">Direct landlord-to-tenant listings, no middlemen fees.</p>
            </div>

            {/* Mobile-friendly search bar */}
            <div className="row justify-content-center">
                <div className="col-md-8">
                    <div className="input-group input-group-lg shadow-sm">
                        <input 
                            type="text" 
                            className="form-control" 
                            placeholder="Enter location (e.g., Parklands, Ngara, South B)..."
                            value={searchTerm}
                            onChange={(e) => setSearchTerm(e.target.value)}
                        />
                        <button className="btn btn-primary px-4">Search</button>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default LandingPage;