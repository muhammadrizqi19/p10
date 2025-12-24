package com.example.retrofitglide.user

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofitglide.DetailActivity
import com.example.retrofitglide.R


class UserAdapter(private val userList: ArrayList<User>)
    : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(
            R.layout.item_user,
            parent,false)
        return UserViewHolder(view)
    }

    // ... di dalam onBindViewHolder ...
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]

        // Tampilkan data ke item_user.xml
        Glide.with(holder.itemView.context)
            .load(user.avatar)
            .circleCrop()
            .into(holder.imgAvatar)

        holder.tvName.text = "${user.first_name} ${user.last_name}"
        holder.tvEmail.text = user.email

        // Fitur Detail Page: Pindah ke DetailActivity saat item diklik
        holder.itemView.setOnClickListener {
            val intent = android.content.Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("EXTRA_NAME", "${user.first_name} ${user.last_name}")
            intent.putExtra("EXTRA_EMAIL", user.email)
            intent.putExtra("EXTRA_AVATAR", user.avatar)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return userList.size
    }


    class UserViewHolder(view: View)
        : RecyclerView.ViewHolder(view){
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvEmail: TextView = view.findViewById(R.id.tvEmail)
        val imgAvatar: ImageView = view.findViewById(R.id.imgAvatar)
    }

    fun setData(users : List<User>) {
        userList.clear()
        userList.addAll(users)
        notifyDataSetChanged()
    }
}