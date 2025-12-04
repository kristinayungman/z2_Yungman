package com.example.wearyung

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

class MovieAdapter (private val movies: List<Movie>) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemImageView: ImageView = itemView.findViewById(R.id.itemImageView)
        val itemTitleTextView: TextView = itemView.findViewById(R.id.itemTitleTextView)
        val itemYearTextView: TextView = itemView.findViewById(R.id.itemYearTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]
        holder.itemTitleTextView.text = movie.title ?: ""
        holder.itemYearTextView.text = movie.year ?: ""

        Picasso.get()
            .load(movie.poster)
            .placeholder(R.drawable.bill_up_close)
            .into(holder.itemImageView)
    }

    override fun getItemCount(): Int = movies.size
}