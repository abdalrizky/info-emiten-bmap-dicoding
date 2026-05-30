package com.abdalrizky.infoemiten.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.abdalrizky.infoemiten.data.model.Emiten
import com.abdalrizky.infoemiten.databinding.ItemRowEmitenBinding
import com.bumptech.glide.Glide

class EmitenAdapter(private val emitenList: List<Emiten>): RecyclerView.Adapter<EmitenAdapter.ViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    inner class ViewHolder(private val binding: ItemRowEmitenBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(emiten: Emiten) {
            binding.apply {
                Glide
                    .with(itemView.context)
                    .load(emiten.logo)
                    .into(ivEmitenLogo)
                tvEmitenName.text = emiten.name
                tvEmitenCode.text = emiten.code
                tvEmitenSector.text = emiten.sector
                tvEmitenSince.text = emiten.since
            }
            itemView.setOnClickListener{ onItemClickCallback.onItemClicked(emiten) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder = ViewHolder(
        ItemRowEmitenBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(emitenList[position])
    }

    override fun getItemCount(): Int = emitenList.count()

    interface OnItemClickCallback {
        fun onItemClicked(data: Emiten)
    }
}