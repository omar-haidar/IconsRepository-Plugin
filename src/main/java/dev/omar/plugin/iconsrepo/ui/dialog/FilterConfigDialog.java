package dev.omar.plugin.iconsrepo.ui.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import org.appdevforall.codeonthego.plugins.base.PluginFragmentHelper;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import dev.omar.plugin.iconsrepo.Main;
import dev.omar.plugin.iconsrepo.R;
import dev.omar.plugin.iconsrepo.ui.fragments.PluginFragment;

public class FilterConfigDialog extends BottomSheetDialog {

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


    private OnApplyConfigurationListener applyConfigurationListener;

    private List<String> libraryOptions = DEFAULT_LIBRARIES;
    private List<String> categoryOptions = DEFAULT_CATEGORIES;
    private List<String> styleOptions = DEFAULT_STYLES;

    private String selectedLibrary = "All";
    private String selectedCategory = "All";
    private String selectedStyle = "All";

    public FilterConfigDialog(@NonNull Context context) {
        this(context, null);
    }

    public FilterConfigDialog(@NonNull Context context, @Nullable OnApplyConfigurationListener listener) {
        super(context);
        this.applyConfigurationListener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LayoutInflater inflater = PluginFragmentHelper.getPluginInflater(Main.PLUGIN_ID,getLayoutInflater());
        setContentView(inflater.inflate(R.layout.dialog_filter_config,null));

        setupViews();
    }

    private void setupViews() {
        MaterialAutoCompleteTextView actvLibrary = findViewById(R.id.actvLibrary);
        MaterialAutoCompleteTextView actvCategory = findViewById(R.id.actvCategory);
        MaterialAutoCompleteTextView actvStyle = findViewById(R.id.actvStyle);
        MaterialButton btnApply = findViewById(R.id.btnApply);
        MaterialButton btnCancel = findViewById(R.id.btnCancel);

        if (actvLibrary != null) {
            setupDropdown(actvLibrary, libraryOptions, selectedLibrary);
        }
        if (actvCategory != null) {
            setupDropdown(actvCategory, categoryOptions, selectedCategory);
        }
        if (actvStyle != null) {
            setupDropdown(actvStyle, styleOptions, selectedStyle);
        }

        if (btnApply != null) {
            btnApply.setOnClickListener(v -> {
                String library = selectedLibrary;
                if (actvLibrary != null && actvLibrary.getText() != null) {
                    String text = actvLibrary.getText().toString().trim();
                    if (!TextUtils.isEmpty(text)) {
                        library = text;
                    }
                }

                String category = selectedCategory;
                if (actvCategory != null && actvCategory.getText() != null) {
                    String text = actvCategory.getText().toString().trim();
                    if (!TextUtils.isEmpty(text)) {
                        category = text;
                    }
                }

                String style = selectedStyle;
                if (actvStyle != null && actvStyle.getText() != null) {
                    String text = actvStyle.getText().toString().trim();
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
                dismiss();
            });
        }

        if (btnCancel != null) {
            btnCancel.setOnClickListener(v -> dismiss());
        }
    }

    private void setupDropdown(@NonNull MaterialAutoCompleteTextView autoCompleteTextView,
                              @NonNull List<String> options,
                              @NonNull String selectedItem) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getContext(),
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
