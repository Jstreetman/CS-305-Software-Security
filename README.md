# CS-305 Software Security - Artemis Financial

## About the Client

Artemis Financial is a financial consulting company that builds individualized financial plans for their clients, including savings, retirement, investments, and insurance. They wanted me to modernize their software and specifically address security vulnerabilities in their web application. The main thing they needed was for me to add a file verification step using checksums so data could be transferred securely, and to make sure the whole application ran over HTTPS instead of plain HTTP.

## What I Did Well

I think I did a good job identifying the vulnerabilities through the dependency check report and then actually fixing the code to use proper encryption. I implemented SHA-256 hashing for the checksum verification endpoint and got the self-signed certificate working with HTTPS on port 8443. Its important to code securely because one breach can destroy a companys reputation and cost millions in damages. For a financial company like Artemis, security isnt optional - their clients are trusting them with sensitive financial data.

## Challenging Parts of the Assessment

Honestly the dependency check tool gave me the most trouble. Getting it configured and running properly took some work since the NVD feeds changed their API requirements. But it was helpful to actually see how many vulnerabilities exist in common libraries - the report found over 200 CVEs across 15 dependencies just from using Spring Boot 2.2.4. That really opened my eyes to how important it is to keep dependencies updated.

## How I Increased Security

I added multiple layers of security to the application:
- Generated a self-signed certificate and configured HTTPS/SSL on port 8443
- Implemented SHA-256 checksum hashing for data verification
- Used PKCS12 keystore format for certificate storage
- Ran the OWASP dependency-check tool to identify vulnerable libraries
- Disabled HTTP so all traffic is encrypted over TLS

In the future I would keep using the OWASP dependency-check plugin as part of the build process and look into upgrading Spring Boot to a supported version. I'd also use tools like static code analysis (SpotBugs, SonarQube) to catch issues earlier.

## Verifying Functionality and Security

After refactoring the code I tested the /hash endpoint over HTTPS to make sure it returned the correct SHA-256 checksum. I also re-ran the dependency check to make sure I didnt introduce any new vulnerabilities with my code changes. The application compiled and ran without errors on port 8443 with SSL enabled.

## Tools and Practices I Used

- Java keytool for generating the self-signed certificate
- Spring Boot SSL configuration via application.properties
- Java MessageDigest API for SHA-256 hashing
- OWASP dependency-check-maven plugin (v12.1.0) for vulnerability scanning
- NVD (National Vulnerability Database) API for CVE data
- Maven for build management

## What I'd Show Employers

I would show the vulnerability assessment report alongside the working secure application code. It demonstrates that I can take an insecure application, identify its weaknesses through proper tooling, and then implement real security improvements like HTTPS encryption and cryptographic hashing. I can also explain the tradeoffs involved and why certain algorithms (SHA-256 over MD5) were chosen. The dependency check report shows I understand that security isnt just about the code you write - its also about the libraries you depend on.
