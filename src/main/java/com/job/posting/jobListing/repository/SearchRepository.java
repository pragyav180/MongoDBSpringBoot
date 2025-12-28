package com.job.posting.jobListing.repository;

import com.job.posting.jobListing.model.Post;

import java.util.List;

public interface SearchRepository {

    List<Post> searchByText(String text);
 }
