terraform {
  required_providers {
    supabase = {
      source = "supabase/supabase"
    }
  }
}

resource "supabase_project" "frzy" {
  name            = "frzy-control"
  region          = "ap-southeast-1"
  password        = var.database_password
  plan            = "free"
}

output "project_url" {
  value = supabase_project.frzy.api_url
}

output "project_key" {
  value     = supabase_project.frzy.anon_key
  sensitive = true
}
