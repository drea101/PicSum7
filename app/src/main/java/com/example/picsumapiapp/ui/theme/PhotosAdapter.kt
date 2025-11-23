package com.example.picsumapiapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.picsumapiapp.R
import com.example.picsumapiapp.model.PicsumPhoto

class PhotosAdapter(
    private val items: MutableList<PicsumPhoto>
) : RecyclerView.Adapter<PhotosAdapter.PhotoVH>() {

    class PhotoVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivThumb: ImageView = itemView.findViewById(R.id.ivThumb)
        val tvAuthor: TextView = itemView.findViewById(R.id.tvAuthor)
        val tvMeta: TextView = itemView.findViewById(R.id.tvMeta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_photo, parent, false)
        return PhotoVH(view)
    }

    override fun onBindViewHolder(holder: PhotoVH, position: Int) {
        val item = items[position]
        holder.tvAuthor.text = item.author
        holder.tvMeta.text = "ID ${item.id} • ${item.width}×${item.height}px"

        // Smaller thumbnail for smoother scrolling
        val thumbUrl = "https://picsum.photos/id/${item.id}/200/200"
        Glide.with(holder.ivThumb)
            .load(thumbUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.ivThumb)
    }

    override fun getItemCount(): Int = items.size

    fun setData(newItems: List<PicsumPhoto>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
