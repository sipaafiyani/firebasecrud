package com.syipa.firebaserealtimeexample

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.syipa.firebaserealtimeexample.databinding.FragmentUpdateBinding
import com.syipa.firebaserealtimeexample.models.Contacts

class UpdateFragment : Fragment() {

    private var _binding: FragmentUpdateBinding? = null
    private val binding get() = _binding!!
    private lateinit var database: DatabaseReference
    private val args: UpdateFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUpdateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        database = FirebaseDatabase.getInstance(
            "https://fir-realtimeexample-753cf-default-rtdb.asia-southeast1.firebasedatabase.app/"
        ).getReference("contacts")

        binding.edtName.setText(args.currentContact.name)
        binding.edtPhone.setText(args.currentContact.phoneNumber)

        binding.btnUpdate.setOnClickListener {
            updateContact()
        }

        // Tambahkan tombol delete di UpdateFragment
        binding.btnDelete.setOnClickListener {
            showDeleteConfirmationDialog(args.currentContact)
        }
    }

    private fun updateContact() {
        val name = binding.edtName.text.toString().trim()
        val phone = binding.edtPhone.text.toString().trim()

        if (name.isEmpty()) {
            binding.edtName.error = "Name required"
            return
        }

        if (phone.isEmpty()) {
            binding.edtPhone.error = "Phone required"
            return
        }

        val updatedContact = Contacts(
            args.currentContact.id,
            name,
            phone
        )

        database.child(args.currentContact.id!!).setValue(updatedContact)
            .addOnSuccessListener {
                Toast.makeText(requireContext(), "Contact updated", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
            .addOnFailureListener { e ->
                Toast.makeText(
                    requireContext(),
                    "Failed to update: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }

    private fun showDeleteConfirmationDialog(contact: Contacts) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Contact")
            .setMessage("Are you sure you want to delete ${contact.name}?")
            .setPositiveButton("Delete") { _, _ ->
                deleteContact(contact)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteContact(contact: Contacts) {
        database.child(contact.id!!).removeValue()
            .addOnSuccessListener {
                Toast.makeText(requireContext(), "Contact deleted", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
            .addOnFailureListener { e ->
                Toast.makeText(
                    requireContext(),
                    "Failed to delete: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}