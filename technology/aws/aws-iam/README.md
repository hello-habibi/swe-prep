# AWS IAM ( Identity Access Management )

- IAM allows you to manage users and their level of access to the aws console.

- It is used to set users, permissions and roles. It allows you to grant access to the different parts of the aws platform.

- Without IAM, Organizations with multiple users must either create multiple user accounts, each with its own billing and subscriptions to AWS products or share an account with a single security credential.

- IAM enables the organization to create multiple users, each with its own security credentials, controlled and billed to a single aws account. IAM allows the user to do only what they need to do as a part of the user's job.

## What is SAML

- Stands for Security Assertion Markup Language.
- An XML-based open-standard for transferring identity data between two parties.
- It enables you to access multiple web applications using only one set of login credentials
- It makes single sign-on (SSO) technology possible by providing a way to authenticate a user only once.

![images](images/working-of-saml.png)

- If a user tries to access the resource on the server, the service provider checks whether the user is authenticated within the system or not. If you are, you skip to step 7, and if you are not, the service provider starts the authentication process.
- The service provider determines the appropriate identity provider for you and redirects the request to the identity provider.
- An authentication request has been sent to the SSO (SINGLE SIGN-ON) service, and SSO service identifies you.
- The SSO service returns with an XHTML document, which contains authentic information required by the service provider in a SAMLResponse parameter.
- The SAMLResponse parameter is passed to the Assertion Consumer Service (ACS) at the service provider.
- The service provider processes the request and creates a security context; you automatically logged in.
- After login, you can request for a resource that you want.
- Finally, the resource is returned to you.

## IAM Identities

- IAM Users
- IAM Groups
- IAM Roles

## IAM Users

- An IAM User is an entity created in AWS that provides a way to interact with AWS resources.
- The main purpose of IAM Users is that they can sign in to the AWS Management Console and can make requests to the AWS services.
- The newly created IAM users have no password and no access key. If a user wants to use the AWS resources using the AWS Management Console, you need to create the user password. If a user wants to interact using the AWS programmatically (using the CLI (Command Line Interface)), you need to create the access key for that user. The credentials created for IAM User are what exactly uniquely identify themselves to AWS.
- The security of the user's credentials can be enhanced by using the feature, i.e., Multi-Factor Authentication.
- The newly created IAM Users do not have permissions, i.e., they are not authorized to access the AWS resources.
- An advantage of using individual IAM Users is that you can assign the permissions individually. You can even assign the administrative permissions, who can administer your AWS resources and also administer other IAM Users.
- Mainly, the user's permissions are set to AWS tasks and resources, i.e., the job assigned to the IAM User. For example, you create an IAM User whose name is `Advita`, you create a password for the user and set the permissions that let her start Amazon EC2 instances and read the data from Amazon RDS database.
- Each IAM User is associated with one and only one AWS account.
- Users are defined within your account, so users do not have to do payment. Any AWS activity performed by a user is billed to your account.

