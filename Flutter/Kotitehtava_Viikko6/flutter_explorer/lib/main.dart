import 'package:url_launcher/url_launcher.dart';
import 'package:flutter/material.dart';

void main() {
  runApp(const WeatherApp());
}

class WeatherApp extends StatelessWidget {
  const WeatherApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Weather Explorer',
      theme: ThemeData(useMaterial3: true, colorSchemeSeed: Colors.blue),
      home: const WeatherScreen(),
    );
  }
}

class WeatherScreen extends StatefulWidget {
  const WeatherScreen({super.key});

  @override
  State<WeatherScreen> createState() => _WeatherScreenState();
}

class _WeatherScreenState extends State<WeatherScreen> {
  String city = 'Tampere';

  final TextEditingController cityController = TextEditingController();

  @override
  void dispose() {
    cityController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Weather App')),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          children: [
            TextField(
              controller: cityController,
              decoration: const InputDecoration(labelText: 'City'),
            ),
            const SizedBox(height: 16),
            FilledButton(
              onPressed: () {
                setState(() {
                  city = cityController.text;
                });
              },
              child: const Text('Search'),
            ),
            OutlinedButton(
              onPressed: () {
                cityController.clear();

                setState(() {
                  city = 'Tampere';
                });
              },
              child: const Text('Clear'),
            ),
            const SizedBox(height: 16),
            WeatherCard(city: city),
          ],
        ),
      ),
    );
  }
}

class WeatherCard extends StatelessWidget {
  final String city;

  const WeatherCard({super.key, required this.city});

  @override
  Widget build(BuildContext context) {
    return Card(
      child: InkWell(
        onTap: () {
          Navigator.push(
            context,
            MaterialPageRoute(
              builder: (context) => CityDetailsScreen(city: city),
            ),
          );
        },
        child: Padding(
          padding: const EdgeInsets.all(24),
          child: Column(
            children: [
              Text(city, style: const TextStyle(fontSize: 24)),
              const Icon(Icons.cloud, size: 64),
              const Text('5 °C'),
              const Text('Cloudy'),
            ],
          ),
        ),
      ),
    );
  }
}

class CityDetailsScreen extends StatelessWidget {
  final String city;

  const CityDetailsScreen({super.key, required this.city});

  Future<void> openWeatherWebsite(BuildContext context) async {
    final uri = Uri.parse('https://www.ilmatieteenlaitos.fi/');

    try {
      final opened = await launchUrl(uri, mode: LaunchMode.externalApplication);

      if (!opened) {
        throw Exception('Could not open website');
      }
    } catch (e) {
      if (!context.mounted) return;

      ScaffoldMessenger.of(context).showSnackBar(
        const SnackBar(content: Text('Could not open weather website.')),
      );
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('City Details')),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text(city, style: const TextStyle(fontSize: 28)),
            const Icon(Icons.cloud, size: 80),
            const Text('5 °C'),
            const Text('Cloudy'),
            const SizedBox(height: 24),
            FilledButton(
              onPressed: () => openWeatherWebsite(context),
              child: const Text('Open weather website'),
            ),
            const SizedBox(height: 8),
            OutlinedButton(
              onPressed: () {
                Navigator.pop(context);
              },
              child: const Text('Back'),
            ),
          ],
        ),
      ),
    );
  }
}
