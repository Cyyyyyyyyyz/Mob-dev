package com.pixelpulse.app

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ProductImagePagerAdapter(
    private val images: List<Int>
) : RecyclerView.Adapter<ProductImagePagerAdapter.ImageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pdp_image, parent, false) as ViewGroup
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        holder.image.setImageResource(images[position])
    }

    override fun getItemCount(): Int = images.size

    class ImageViewHolder(root: ViewGroup) : RecyclerView.ViewHolder(root) {
        val image: ImageView = root.findViewById(R.id.imgProduct)
    }
}
