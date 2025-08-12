package com.syipa.firebaserealtimeexample

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.syipa.firebaserealtimeexample.databinding.ItemContactBinding
import com.syipa.firebaserealtimeexample.models.Contacts

class ContactsAdapter(
    private val contactsList: List<Contacts>,
    private val onItemClick: (Contacts) -> Unit,
    private val onDeleteClick: (Contacts) -> Unit
) : RecyclerView.Adapter<ContactsAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemContactBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(contact: Contacts) {
            binding.tvId.text = contact.id
            binding.tvName.text = contact.name
            binding.tvPhone.text = contact.phoneNumber

            // Handle click on item
            binding.root.setOnClickListener {
                onItemClick(contact)
            }

            // Handle delete button click
            binding.btnDelete.setOnClickListener {
                onDeleteClick(contact)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemContactBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(contactsList[position])
    }

    override fun getItemCount() = contactsList.size
}