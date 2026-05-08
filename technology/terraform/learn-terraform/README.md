# Learning Terraform

## Expression

### Types & Values

The result of an expression is a value. All values have a type, which dictates where that value can be used and what transformations can be applied to it.

- **string**: `hello`
- **number**: `15`, `15.342`
- **bool**: `true`, `false`
- **list(tuples)**: `["us-west-1a", "us-west-1c"]`, can access using index (0,1,2...)
- **set**: collection of `unique` identifiers.
- **map**: `{name="Doe", age=52}`

**Type Conversion**:

- true converts to "true", and vice-versa
- false converts to "false", and vice-versa
- 15 converts to "15", and vice-versa

**Declare a variable**:

```tf
variable "name" {
     type = string
     default = "Mark"
  
}
variable "number" {
     type = bool
     default = true
  
}
variable "distance" {
     type = number
     default = 5
  
}
variable "jedi" {
     type = map
     default = {
     filename = "/root/first-jedi"
     content = "phanius"
     }
  
}

variable "gender" {
     type = list(string)
     default = ["Male", "Female"]
}
variable "hard_drive" {
     type = map
     default = {
          slow = "HHD"
          fast = "SSD"
     }
}
variable "users" {
     type = set(string)
     default = ["tom", "jerry", "pluto", "daffy", "donald", "jerry", "chip", "dale"]
}
```

- Access `hard_drive`, `slow`

```tf
var.hard_drive['slow']
```