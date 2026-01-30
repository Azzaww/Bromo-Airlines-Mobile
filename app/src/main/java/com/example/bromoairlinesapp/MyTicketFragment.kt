package com.example.bromoairlinesapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bromoairlinesapp.databinding.CardTiketBinding
import com.example.bromoairlinesapp.databinding.FragmentMyTicketBinding

class MyTicketFragment : Fragment() {

    private lateinit var binding: FragmentMyTicketBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMyTicketBinding.inflate(inflater)

        val adapter = object : RecyclerView.Adapter<TicketViewHolder>() {
            override fun onCreateViewHolder(
                parent: ViewGroup,
                viewType: Int
            ): TicketViewHolder {
                val view = CardTiketBinding.inflate(inflater, parent, false)
                return TicketViewHolder(view)
            }

            override fun onBindViewHolder(
                holder: TicketViewHolder,
                position: Int
            ) {

            }

            override fun getItemCount(): Int {
                return 10

            }

        }
        binding.rvMyTicket.adapter = adapter
        binding.rvMyTicket.layoutManager = LinearLayoutManager(this.context)
        return binding.root
    }

    class TicketViewHolder(val binding: CardTiketBinding) : RecyclerView.ViewHolder(binding.root)
}