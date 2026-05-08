resource local_sensitive_file "test" {
  source = "source.txt"
  filename             = "${path.module}/files/newsrc.txt"
  file_permission      = 0777
  directory_permission = 0777
}
