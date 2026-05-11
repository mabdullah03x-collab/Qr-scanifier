package com.abdullahs.qrscanifier.app.ui.screens.create.qr

import android.content.Intent
import android.content.pm.ResolveInfo
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.abdullahs.qrscanifier.app.databinding.FragmentCreateQrCodeAppBinding
import com.abdullahs.qrscanifier.app.model.schema.App
import com.abdullahs.qrscanifier.app.model.schema.Schema
import com.abdullahs.qrscanifier.app.ui.screens.create.BaseCreateBarcodeFragment
import com.abdullahs.qrscanifier.app.utils.extension.showError
import com.abdullahs.qrscanifier.app.utils.extension.unsafeLazy
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class CreateQrCodeAppFragment : BaseCreateBarcodeFragment() {
    private lateinit var binding: FragmentCreateQrCodeAppBinding
    private val appAdapter by unsafeLazy { AppAdapter(parentActivity) }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreateQrCodeAppBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initRecyclerView()
        loadApps()
    }

    override fun getBarcodeSchema(): Schema {
        return App.fromPackage("")
    }

    private fun initRecyclerView() {
        binding.recyclerViewApps.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = appAdapter
        }
    }

    private fun loadApps() {
        viewLifecycleOwner.lifecycleScope.launch {
            flow { emit(getApps()) }
                .flowOn(Dispatchers.IO)
                .onStart { showLoading(true) }
                .catch { error ->
                    showLoading(false)
                    showError(error)
                }
                .collect { apps ->
                    showLoading(false)
                    showApps(apps)
                }
        }
    }

    private fun getApps(): List<ResolveInfo> {
        val mainIntent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        return requireContext().packageManager.queryIntentActivities(mainIntent, 0)
            .filter { it.activityInfo?.packageName != null }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBarLoading.isVisible = isLoading
        binding.recyclerViewApps.isVisible = isLoading.not()
    }

    private fun showApps(apps: List<ResolveInfo>) {
        appAdapter.submitList(apps)
    }
}