package com.nuranatak.weatherapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nuranatak.weatherapp.data.model.CountryCityData
import com.nuranatak.weatherapp.ui.components.ThemeSwitch
import com.nuranatak.weatherapp.ui.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    modifier: Modifier = Modifier,
    isDarkMode: Boolean = false,
    onThemeToggle: () -> Unit = {},
    viewModel: WeatherViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedCountry by remember { mutableStateOf<com.nuranatak.weatherapp.data.model.Country?>(null) }
    var selectedCity by remember { mutableStateOf<com.nuranatak.weatherapp.data.model.City?>(null) }
    var showCountryDropdown by remember { mutableStateOf(false) }
    var showCityDropdown by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Weather App",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Theme Switch
        ThemeSwitch(
            isDarkMode = isDarkMode,
            onThemeToggle = onThemeToggle,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        // Country Selection
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            onClick = { showCountryDropdown = !showCountryDropdown }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedCountry?.name ?: "Select Country",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = if (showCountryDropdown) "▲" else "▼",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Country Dropdown
        if (showCountryDropdown) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 200.dp)
                    .padding(bottom = 16.dp)
            ) {
                items(CountryCityData.countries) { country ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        onClick = {
                            selectedCountry = country
                            selectedCity = null
                            showCountryDropdown = false
                            showCityDropdown = false
                        }
                    ) {
                        Text(
                            text = country.name,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        // City Selection
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            onClick = { 
                if (selectedCountry != null) {
                    showCityDropdown = !showCityDropdown
                }
            },
            enabled = selectedCountry != null
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedCity?.name ?: "Select City",
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (selectedCountry != null) 
                        MaterialTheme.colorScheme.onSurface 
                    else 
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = if (showCityDropdown) "▲" else "▼",
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (selectedCountry != null) 
                        MaterialTheme.colorScheme.onSurface 
                    else 
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }

        // City Dropdown
        if (showCityDropdown && selectedCountry != null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 200.dp)
                    .padding(bottom = 16.dp)
            ) {
                items(CountryCityData.getCitiesByCountry(selectedCountry!!.code)) { city ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp),
                                onClick = {
                                    selectedCity = city
                                    showCityDropdown = false
                                }
                            ) {
                                Text(
                                    text = city.name,
                                    modifier = Modifier.padding(16.dp),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }

        // Search Button
        Button(
            onClick = {
                if (selectedCity != null) {
                    viewModel.searchWeather(selectedCity!!.name)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            enabled = selectedCity != null && !uiState.isLoading
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(if (uiState.isLoading) "Searching..." else "Search Weather")
        }

        // Weather Result
        when {
            uiState.error != null -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = "Error: ${uiState.error}",
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        textAlign = TextAlign.Center
                    )
                }
            }
            uiState.weatherData != null -> {
                uiState.weatherData?.let { weatherData ->
                    WeatherCard(weatherData = weatherData)
                }
            }
        }
    }
}
