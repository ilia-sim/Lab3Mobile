package ru.simonov.lab3_mobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipsAdapter (
    private val tipsList: List<Tip>,
    private val onClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipsAdapter.TipViewHolder>() {
    class TipViewHolder (view: View) : RecyclerView.ViewHolder(view) {
        val day = view.findViewById<TextView>(R.id.dayNumber)
        val title = view.findViewById<TextView>(R.id.titleText)
        val image = view.findViewById<ImageView>(R.id.imageView)
        val desc = view.findViewById<TextView>(R.id.tipDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tipsList[position]
        holder.day.text = holder.itemView.context.getString(R.string.dayText, tip.dayNumber)
        holder.image.setImageResource(tip.imgRes)
        holder.title.setText(tip.titleRes)
        holder.desc.setText(tip.descRes)

        holder.itemView.setOnClickListener {
            onClick(tip)
        }
    }

    override fun getItemCount(): Int {
        return tipsList.size
    }

}