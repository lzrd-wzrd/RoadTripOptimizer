# Benchmarking Tests for /api/tour

This folder contains Postman collections for benchmarking the `/api/tour` endpoint with dynamically generated places (1,000 places in this case).

## How to Run in Postman
1. Open **Postman**.
2. Import the collection file: `Benchmarking_1000_Places.postman_collection.json`.
3. Run the collection manually by selecting the `Benchmarking 1,000 places` request.
4. The test will dynamically generate 1,000 places, send the request to the `/api/tour` endpoint, and log the response time.
5. View the response time in the **Test Results** section or by opening the **Postman Console** (`Ctrl + Alt + C`).

## Files
- **nolschro Benchmarking_1000_Places.postman_collection.json**: The Postman collection that benchmarks the `/api/tour` endpoint with 1,000 places.

## Additional Notes
- The response time is validated and logged in the Postman Console.
- You can adjust the number of places dynamically by modifying the Pre-request Script in Postman.
