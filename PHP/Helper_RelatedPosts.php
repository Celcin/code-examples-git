<?php

require_once 'Helper_DisplayRelatedSection.php';

class Helper_RelatedPosts
{
          private $post;
          private $appropriate_links;
          private $post_archive_link;

          public function __construct($post, $appropriate_links = [], $post_archive_link = "")
          {
                    $this ->post = $post;
                    $this ->appropriate_links =  $appropriate_links;
                    $this ->post_archive_link = $post_archive_link;
          }

          // RELATED CONTENT FOR "POST" POST TYPE

          private function get_related_posts()
          {
                    $related_posts = [];

                    if ($this->appropriate_links && !empty($this->appropriate_links[0]['post']))
                    {
                              foreach ($this->appropriate_links[0]['post'] as $post_ID)
                              {
                                        $post = get_post($post_ID);
                                        if ($post)
                                        {
                                                  $related_posts[] = $post;
                                        }
                              }

                              return $related_posts;
                    }
                    else
                    {
                              return false;
                    }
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

          private function get_posts_from_category($exluded_posts)
          {
                    $categories = get_the_category($this->post->ID);

                    return get_posts(
                              [
                                        'post_type'    => [ 'post'],
				'numberposts'  => 5,
				'post__not_in' => array_column(array_merge([$this->post], $exluded_posts), "ID"),
                                        'post_status'  => 'publish',
                                        'orderby'      => 'rand',
                                        'order'        => 'ASC',
                                        'tax_query'    => [
                                        [
                                                  'taxonomy' => 'category',
                                                  'field'    => 'slug',
                                                  'terms'    => array_column($categories, 'slug')
                                        ],
                                        ],
                              ]
                    );
          }

          private function get_random_posts($exluded_posts)
          {
                    return get_posts(
                              [
                                        'post_type'    => [ 'post'],
                                        'numberposts'  => 5,
                                        'post__not_in' => array_column(array_merge([$this->post], $exluded_posts), "ID"),
                                        'post_status'  => 'publish',
                                        'orderby'      => 'rand',
                              ]
                    );
          }

          private function fill_related_posts($related_posts, $additional_posts, $numberOfElements)
          {
                    while (count($related_posts) < $numberOfElements && !empty($additional_posts))
                    {
                              $related_posts[] = array_shift($additional_posts);
                    }
                    return $related_posts;
          }

          public function process_related_posts()
          {
                    $related_posts = $this->get_related_posts();

                    if($related_posts)
                    {
                              $related_posts = $this->filter_post_after_publicity($related_posts);

                              if(count($related_posts) < 3)
                              {
                                        $category_post = $this->get_posts_from_category($related_posts);
                                        $this->fill_related_posts($related_posts, $category_post, 3);
                              }

                              if(count($related_posts) < 3)
                              {
                                        $random_posts = $this->get_random_posts($related_posts);
                                        $this->fill_related_posts($related_posts, $random_posts, 3);
                              }
                    }
                    else
                    {
                              return;
                    }

                    return $related_posts;
          }

          //RELATED CONTENT FOR "KNOWHOW" SECTION

          public function get_related_knowhow()
          {
                    $knowhow_category = wp_get_post_terms($this->post->ID, 'knowhow-category');

                    return  get_posts(
                              [
                                        'post_type'    => 'knowhow',
                                        'numberposts'  => 3,
                                        'post__not_in' => [$this->post->ID],
                                        'orderby'      => 'rand',
                                        'order'        => 'ASC',
                                        'tax_query'    => [
                                                  [
                                                            'taxonomy' => 'knowhow-category',
                                                            'field'    => 'slug',
                                                            'terms'    => $knowhow_category[0]->slug,
                                                  ],
                                        ],
                              ]
                    );
          }

          //RELATED CONTENT FOR "SERVICES (ANGEBOTE)" SECTION

          public function process_related_services($additional_service_offers)
          {
                    $additional_services = [];

                    foreach($additional_service_offers as $service)
                    {
                              $string_split = explode('_', $service["knowhow_offers_link"]);
                              $blog_ID = (int) $string_split[0];
                              $post_ID = (int) $string_split[1];

                              // Use the blog ID of the site where the post exists
                              switch_to_blog($blog_ID); 
                              $post =  get_post($post_ID);
                              $post->source_blog_id = $blog_ID;  // Hacky but effective: attach blog ID as a property to the post object
                              $additional_services[] = $post;
                              restore_current_blog();
                    }
                    return $additional_services;
          }

          public function display_related_content($related_content,$headline )
          {
                    $DisplayRelatedSectionHelper = new Helper_DisplayRelatedSection();                  
                    $DisplayRelatedSectionHelper->display_related_content_section($related_content, $headline, $this->post_archive_link);
          }
}