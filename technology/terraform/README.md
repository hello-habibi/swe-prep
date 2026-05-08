# Infrastructure as Code (IaC)

## Types of IaC Tools

| Configuration Management   | Server Templating | Provisioning Tools             |
| -------------------------- | ----------------- | ------------------------------ |
| Ansible, Puppet, SALTSTACK | Docker, Packer    | **Terraform**, CloudFoundation |


## System Provisioning

System provisioning is the process of setting up infrastructure in the cloud, including establishing user, system, and service access to the applications, data, and cloud resources. The benefits of automatic system provisioning are, reduced human errors during the deployment.

## What is Terraform?

Terraform is free, open-source, cross-platform single binary application, that helps to build, manage, destroy infrastructure in a matter of minutes. One of the biggest advantages of terraform is ability to deploy infrastructure across multiple platforms, including private and public.

## Providers

![images](images/providers.jpeg)

## Install Terraform

```bash
$ wget https://release.hasicrop.com/terraform/0.13.0/terraform_0.13.0_linux_amd64.zip
$ uzip terraform_0.13.0_linux_amd64.zip
$ mv terraform /usr/local/bin
$ terraform version
.... Terraform v0.13.0
```

## HasiCrop Configuration Language (HCL)

> Declarative language - .tf (extension)

### Understand Very Basics

```
<block> <parameters> {
  arguments.....
}

Example:

resource "local_file" pet {
  filename = "root/pet.txt"
  content = "This is a demo. My favorite pet is nothing...!"
}

```

#### Create local folder

```bash
nahid@ubuntu:~/Desktop/tf $ mkdir root
mkdir: created directory 'root'
nahid@ubuntu:~/Desktop/tf $ ls
root
nahid@ubuntu:~/Desktop/tf $ cd root/
nahid@ubuntu:~/.../tf/root $ ls
nahid@ubuntu:~/.../tf/root $ mkdir terraform-local-file
mkdir: created directory 'terraform-local-file'
nahid@ubuntu:~/.../tf/root $ cd terraform-local-file/
nahid@ubuntu:~/.../root/terraform-local-file $ ls
nahid@ubuntu:~/.../root/terraform-local-file $ vim local.tf
```

#### Write `hcl` Script

```tf
resource "local_file" "pet" {
	filename = "root/pets.txt"
	content = "we love pets"
}
```

#### terraform init

```bash
nahid@ubuntu:~/.../root/terraform-local-file $ terraform init

Initializing the backend...

Initializing provider plugins...
- Finding latest version of hashicorp/local...
- Installing hashicorp/local v2.4.0...
- Installed hashicorp/local v2.4.0 (signed by HashiCorp)

Terraform has created a lock file .terraform.lock.hcl to record the provider
selections it made above. Include this file in your version control repository
so that Terraform can guarantee to make the same selections by default when
you run "terraform init" in the future.

Terraform has been successfully initialized!

You may now begin working with Terraform. Try running "terraform plan" to see
any changes that are required for your infrastructure. All Terraform commands
should now work.

If you ever set or change modules or backend configuration for Terraform,
rerun this command to reinitialize your working directory. If you forget, other
commands will detect it and remind you to do so if necessary.

nahid@ubuntu:~/.../root/terraform-local-file $ l.
.terraform  .terraform.lock.hcl
nahid@ubuntu:~/.../root/terraform-local-file $ ls
local.tf
```

#### terraform plan

```bash
nahid@ubuntu:~/.../root/terraform-local-file $ terraform plan

Terraform used the selected providers to generate the following execution plan. Resource
actions are indicated with the following symbols:
  + create

Terraform will perform the following actions:

  # local_file.pet will be created
  + resource "local_file" "pet" {
      + content              = "we love pets"
      + content_base64sha256 = (known after apply)
      + content_base64sha512 = (known after apply)
      + content_md5          = (known after apply)
      + content_sha1         = (known after apply)
      + content_sha256       = (known after apply)
      + content_sha512       = (known after apply)
      + directory_permission = "0777"
      + file_permission      = "0777"
      + filename             = "root/pets.txt"
      + id                   = (known after apply)
    }

Plan: 1 to add, 0 to change, 0 to destroy.

────────────────────────────────────────────────────────────────────────────────────────────

Note: You didn't use the -out option to save this plan, so Terraform can't guarantee to take
exactly these actions if you run "terraform apply" now.
```

#### terraform apply

```bash
nahid@ubuntu:~/.../root/terraform-local-file $ terraform apply

Terraform used the selected providers to generate the following execution plan. Resource actions are
indicated with the following symbols:
  + create

Terraform will perform the following actions:

  # local_file.pet will be created
  + resource "local_file" "pet" {
      + content              = "we love pets"
      + content_base64sha256 = (known after apply)
      + content_base64sha512 = (known after apply)
      + content_md5          = (known after apply)
      + content_sha1         = (known after apply)
      + content_sha256       = (known after apply)
      + content_sha512       = (known after apply)
      + directory_permission = "0777"
      + file_permission      = "0777"
      + filename             = "root/pets.txt"
      + id                   = (known after apply)
    }

Plan: 1 to add, 0 to change, 0 to destroy.

Do you want to perform these actions?
  Terraform will perform the actions described above.
  Only 'yes' will be accepted to approve.

Do you want to perform these actions?
  Terraform will perform the actions described above.
  Only 'yes' will be accepted to approve.

  Enter a value: yes

local_file.pet: Creating...
local_file.pet: Creation complete after 0s [id=d87a5018d4e1c1e1644d11eafcdf53a95c8968ef]

Apply complete! Resources: 1 added, 0 changed, 0 destroyed.
```

#### Show the results

```bash
nahid@ubuntu:~/.../root/terraform-local-file $ ls
local.tf  root  terraform.tfstate
nahid@ubuntu:~/.../root/terraform-local-file $ cat root/pets.txt 
we love petsnahid@ubuntu:~/.../root/terraform-local-file $ 
```

## Type of Providers

Terraform providers can be categorized into different types based on their source:

**Official Providers**:

These are providers officially maintained and supported by HashiCorp, the company behind Terraform. Official providers typically have names like "hashicorp/providername."

**Community Providers**:

These are providers created and maintained by the Terraform community. The provider source "nbering/ansible" indicates that it's a community provider because it is not under the "hashicorp" namespace.

**Partner Providers**:

Some providers are developed and maintained by third-party companies in collaboration with HashiCorp. These may be labeled as partner providers.
