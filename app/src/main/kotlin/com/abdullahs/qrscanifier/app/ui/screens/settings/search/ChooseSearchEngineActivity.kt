package com.abdullahs.qrscanifier.app.ui.screens.settings.search

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import com.abdullahs.qrscanifier.app.databinding.ActivityChooseSearchEngineBinding
import com.abdullahs.qrscanifier.app.domain.settings.Settings
import com.abdullahs.qrscanifier.app.model.SearchEngine
import com.abdullahs.qrscanifier.app.ui.components.navigation.BaseActivity
import com.abdullahs.qrscanifier.app.ui.components.views.SettingsRadioButton
import com.abdullahs.qrscanifier.app.utils.extension.unsafeLazy
import com.abdullahs.qrscanifier.app.utils.helpers.EdgeToEdgeHelper
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import org.koin.android.ext.android.inject

class ChooseSearchEngineActivity : BaseActivity() {
    private lateinit var binding: ActivityChooseSearchEngineBinding
    private val settings: Settings by inject()

    companion object {
        fun start(context: Context) {
            val intent = Intent(context, ChooseSearchEngineActivity::class.java)
            context.startActivity(intent)
        }
    }

    private val buttons by unsafeLazy {
        listOf(
            binding.buttonNone,
            binding.buttonAskEveryTime,
            binding.buttonBing,
            binding.buttonDuckDuckGo,
            binding.buttonGoogle,
            binding.buttonQwant,
            binding.buttonStartpage,
            binding.buttonYahoo,
            binding.buttonYandex
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChooseSearchEngineBinding.inflate(layoutInflater)
        EdgeToEdgeHelper.applyEdgeToEdge(window = window, view = binding.root)
        setContentView(binding.root)
        showInitialValue()
        handleSettingsChanged()
        FastScrollerBuilder(binding.scrollView).useMd2Style().build()
    }

    private fun showInitialValue() {
        when (settings.searchEngine) {
            SearchEngine.NONE -> binding.buttonNone.isChecked = true
            SearchEngine.ASK_EVERY_TIME -> binding.buttonAskEveryTime.isChecked = true
            SearchEngine.STARTPAGE -> binding.buttonStartpage.isChecked = true
            SearchEngine.BING -> binding.buttonBing.isChecked = true
            SearchEngine.DUCK_DUCK_GO -> binding.buttonDuckDuckGo.isChecked = true
            SearchEngine.GOOGLE -> binding.buttonGoogle.isChecked = true
            SearchEngine.QWANT -> binding.buttonQwant.isChecked = true
            SearchEngine.YAHOO -> binding.buttonYahoo.isChecked = true
            SearchEngine.YANDEX -> binding.buttonYandex.isChecked = true
        }
    }

    private fun handleSettingsChanged() {
        binding.buttonNone.setCheckedChangedListener(SearchEngine.NONE)
        binding.buttonAskEveryTime.setCheckedChangedListener(SearchEngine.ASK_EVERY_TIME)
        binding.buttonBing.setCheckedChangedListener(SearchEngine.BING)
        binding.buttonStartpage.setCheckedChangedListener(SearchEngine.STARTPAGE)
        binding.buttonDuckDuckGo.setCheckedChangedListener(SearchEngine.DUCK_DUCK_GO)
        binding.buttonGoogle.setCheckedChangedListener(SearchEngine.GOOGLE)
        binding.buttonQwant.setCheckedChangedListener(SearchEngine.QWANT)
        binding.buttonYahoo.setCheckedChangedListener(SearchEngine.YAHOO)
        binding.buttonYandex.setCheckedChangedListener(SearchEngine.YANDEX)
    }

    private fun SettingsRadioButton.setCheckedChangedListener(searchEngine: SearchEngine) {
        setCheckedChangedListener { isChecked ->
            if (isChecked) {
                uncheckOtherButtons(this)
                settings.searchEngine = searchEngine
            }
        }
    }

    private fun uncheckOtherButtons(checkedButton: View) {
        buttons.forEach { button ->
            if (checkedButton !== button) {
                button.isChecked = false
            }
        }
    }
}