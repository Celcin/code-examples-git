<?php

class Helper_Sidebar
{
          private $theme_name;
          private $merged_sidebar;
          private $sidebar_service;

          public function __construct($theme_name, $downloads, $webinars)
          {
                    $this->theme_name = $theme_name;
                    $this->merged_sidebar = $this->filter_post_after_publicity($this->merge_arrays($webinars, $downloads));
                    $this->select_sidebar_service();
          }

          private function merge_arrays($array1, $array2)
          {
                    return array_merge((array) $array1, (array) $array2);

          }

          private function filter_post_after_publicity($array)
          {
                    return array_filter
                    (
                              $array,
                              function ($post)
                              {
                                        return $post->post_status === 'publish';
                              }
                    );
          }

          private function select_sidebar_service()
          {
                    // Load the sidebar service list
                    $service_map = require_once __DIR__ . '/sidebar_config.php';

                    // Check if the theme name exists in the map
                    if (isset($service_map[$this->theme_name]))
                    {
                              $class_name = $service_map[$this->theme_name];

                              // Construct the expected file path (adjust this if needed)
                              $file_path = __DIR__ . "/{$class_name}.php";

                              // Check if the service file exists and include it
                              if (file_exists($file_path))
                              {
                                        require_once $file_path;
                              }

                              // Ensure the class exists before instantiating
                              if (class_exists($class_name))
                              {
                                        $this->sidebar_service = new $class_name($this->merged_sidebar);
                                        return;
                              }
                    }
                    // Default case if no matching service is found
                    $this->sidebar_service = null;
          }

          public function process_sidebar()
          {
                    if(!is_null($this->sidebar_service))
                    {
                              $this->sidebar_service->process_sidebar();
                    }
          }
}