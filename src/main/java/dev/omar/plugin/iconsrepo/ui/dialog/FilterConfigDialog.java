package dev.omar.plugin.iconsrepo.ui.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import dev.omar.plugin.iconsrepo.databinding.DialogFilterConfigBinding;

public class FilterConfigDialog {

    public static final List<String> DEFAULT_LIBRARIES = Collections.unmodifiableList(
            Arrays.asList("All", "Material Symbols", "Material Symbols Light")
    );

    public static final List<String> DEFAULT_CATEGORIES = Collections.unmodifiableList(
            Arrays.asList(
                    "All", "Action", "Alert", "AV", "Communication", "Content",
                    "Device", "Editor", "File", "Hardware", "Home", "Image",
                    "Maps", "Navigation", "Notification", "Places", "Search",
                    "Social", "Toggle"
            )
    );

    public static final List<String> DEFAULT_STYLES = Collections.unmodifiableList(
            Arrays.asList("All", "Outlined", "Filled", "Rounded", "Sharp", "Two-tone")
    );

    @FunctionalInterface
    public interface OnApplyConfigurationListener {
        void onConfigApplied(@NonNull String library, @NonNull String category, @NonNull String style);
    }

    private final Context context;
    private final LayoutInflater inflater;

    private OnApplyConfigurationListener applyConfigurationListener;

    private List<String> libraryOptions = DEFAULT_LIBRARIES;
    private List<String> categoryOptions = DEFAULT_CATEGORIES;
    private List<String> styleOptions = DEFAULT_STYLES;

    private String selectedLibrary = "All";
    private String selectedCategory = "All";
    private String selectedStyle = "All";

    public FilterConfigDialog(@NonNull Context context, @NonNull LayoutInflater inflater) {
        this(context, inflater, null);
    }

    public FilterConfigDialog(
            @NonNull Context context,
            @NonNull LayoutInflater inflater,
            @Nullable OnApplyConfigurationListener listener) {
        this.context = context;
        this.inflater = inflater;
        this.applyConfigurationListener = listener;
    }

    public BottomSheetDialog showFilterConfigDialog() {
        final DialogFilterConfigBinding binding = DialogFilterConfigBinding.inflate(inflater);
        final BottomSheetDialog dialog = new BottomSheetDialog(context);
        dialog.setContentView(binding.getRoot());

        setupViews(binding, dialog);

        dialog.show();
        return dialog;
    }

    public BottomSheetDialog show() {
        return showFilterConfigDialog();
    }

    private void setupViews(@NonNull DialogFilterConfigBinding binding, @NonNull BottomSheetDialog dialog) {
        setupDropdown(binding.actvLibrary, libraryOptions, selectedLibrary);
        setupDropdown(binding.actvCategory, categoryOptions, selectedCategory);
        setupDropdown(binding.actvStyle, styleOptions, selectedStyle);

        binding.btnApply.setOnClickListener(v -> {
            String library = selectedLibrary;
            if (binding.actvLibrary.getText() != null) {
                String text = binding.actvLibrary.getText().toString().trim();
                if (!TextUtils.isEmpty(text)) {
                    library = text;
                }
            }

            String category = selectedCategory;
            if (binding.actvCategory.getText() != null) {
                String text = binding.actvCategory.getText().toString().trim();
                if (!TextUtils.isEmpty(text)) {
                    category = text;
                }
            }

            String style = selectedStyle;
            if (binding.actvStyle.getText() != null) {
                String text = binding.actvStyle.getText().toString().trim();
                if (!TextUtils.isEmpty(text)) {
                    style = text;
                }
            }

            selectedLibrary = library;
            selectedCategory = category;
            selectedStyle = style;

            if (applyConfigurationListener != null) {
                applyConfigurationListener.onConfigApplied(library, category, style);
            }
            dialog.dismiss();
        });

        binding.btnCancel.setOnClickListener(v -> dialog.dismiss());
    }

    private void setupDropdown(@NonNull MaterialAutoCompleteTextView autoCompleteTextView,
                              @NonNull List<String> options,
                              @NonNull String selectedItem) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_dropdown_item_1line,
                options
        );
        autoCompleteTextView.setAdapter(adapter);
        autoCompleteTextView.setText(selectedItem, false);
    }

    public FilterConfigDialog setOnApplyConfigurationListener(@Nullable OnApplyConfigurationListener listener) {
        this.applyConfigurationListener = listener;
        return this;
    }

    public FilterConfigDialog setApplyListener(@Nullable OnApplyConfigurationListener listener) {
        return setOnApplyConfigurationListener(listener);
    }

    public FilterConfigDialog setSelectedConfiguration(@Nullable String library,
                                                        @Nullable String category,
                                                        @Nullable String style) {
        if (library != null) {
            this.selectedLibrary = library;
        }
        if (category != null) {
            this.selectedCategory = category;
        }
        if (style != null) {
            this.selectedStyle = style;
        }
        return this;
    }

    public FilterConfigDialog setFilterOptions(@Nullable List<String> libraries,
                                                @Nullable List<String> categories,
                                                @Nullable List<String> styles) {
        if (libraries != null) {
            this.libraryOptions = libraries;
        }
        if (categories != null) {
            this.categoryOptions = categories;
        }
        if (styles != null) {
            this.styleOptions = styles;
        }
        return this;
    }
}
