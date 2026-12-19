package dev.omar.plugin.iconsrepo.ui.dialog

import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import dev.omar.plugin.iconsrepo.R

class FilterConfigDialog @JvmOverloads constructor(
    context: Context,
    listener: OnApplyConfigurationListener? = null
) : BottomSheetDialog(context) {

    private var applyConfigurationListener: OnApplyConfigurationListener? = listener

    private var libraryOptions: List<String> = DEFAULT_LIBRARIES
    private var categoryOptions: List<String> = DEFAULT_CATEGORIES
    private var styleOptions: List<String> = DEFAULT_STYLES

    private var selectedLibrary: String = "All"
    private var selectedCategory: String = "All"
    private var selectedStyle: String = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog_filter_config)

        setupViews()
    }

    private fun setupViews() {
        val actvLibrary = findViewById<MaterialAutoCompleteTextView>(R.id.actvLibrary)
        val actvCategory = findViewById<MaterialAutoCompleteTextView>(R.id.actvCategory)
        val actvStyle = findViewById<MaterialAutoCompleteTextView>(R.id.actvStyle)
        val btnApply = findViewById<MaterialButton>(R.id.btnApply)
        val btnCancel = findViewById<MaterialButton>(R.id.btnCancel)

        actvLibrary?.let { setupDropdown(it, libraryOptions, selectedLibrary) }
        actvCategory?.let { setupDropdown(it, categoryOptions, selectedCategory) }
        actvStyle?.let { setupDropdown(it, styleOptions, selectedStyle) }

        btnApply?.setOnClickListener {
            val library = actvLibrary?.text?.toString()?.takeIf { it.isNotBlank() } ?: selectedLibrary
            val category = actvCategory?.text?.toString()?.takeIf { it.isNotBlank() } ?: selectedCategory
            val style = actvStyle?.text?.toString()?.takeIf { it.isNotBlank() } ?: selectedStyle

            selectedLibrary = library
            selectedCategory = category
            selectedStyle = style

            applyConfigurationListener?.onConfigApplied(library, category, style)
            dismiss()
        }

        btnCancel?.setOnClickListener {
            dismiss()
        }
    }

    private fun setupDropdown(
        autoCompleteTextView: MaterialAutoCompleteTextView,
        options: List<String>,
        selectedItem: String
    ) {
        val adapter = ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line, options)
        autoCompleteTextView.setAdapter(adapter)
        autoCompleteTextView.setText(selectedItem, false)
    }

    fun setOnApplyConfigurationListener(listener: OnApplyConfigurationListener?): FilterConfigDialog {
        this.applyConfigurationListener = listener
        return this
    }

    fun setApplyListener(listener: OnApplyConfigurationListener?): FilterConfigDialog {
        return setOnApplyConfigurationListener(listener)
    }

    fun setSelectedConfiguration(
        library: String? = null,
        category: String? = null,
        style: String? = null
    ): FilterConfigDialog {
        library?.let { this.selectedLibrary = it }
        category?.let { this.selectedCategory = it }
        style?.let { this.selectedStyle = it }
        return this
    }

    fun setFilterOptions(
        libraries: List<String>? = null,
        categories: List<String>? = null,
        styles: List<String>? = null
    ): FilterConfigDialog {
        libraries?.let { this.libraryOptions = it }
        categories?.let { this.categoryOptions = it }
        styles?.let { this.styleOptions = it }
        return this
    }

    fun interface OnApplyConfigurationListener {
        fun onConfigApplied(library: String, category: String, style: String)
    }

    companion object {
        val DEFAULT_LIBRARIES = listOf("All", "Material Symbols", "Material Symbols Light")
        val DEFAULT_CATEGORIES = listOf(
            "All", "Action", "Alert", "AV", "Communication", "Content",
            "Device", "Editor", "File", "Hardware", "Home", "Image",
            "Maps", "Navigation", "Notification", "Places", "Search",
            "Social", "Toggle"
        )
        val DEFAULT_STYLES = listOf("All", "Outlined", "Filled", "Rounded", "Sharp", "Two-tone")
    }
}

typealias OnApplyConfiguration = FilterConfigDialog.OnApplyConfigurationListener
