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
      theme: ThemeData(
        useMaterial3: true,
        colorSchemeSeed: Colors.blue,
      ),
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

  final TextEditingController cityController =
  TextEditingController();

  @override
  void dispose() {
    cityController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Weather App'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          children: [
            TextField(
              controller: cityController,
              decoration: const InputDecoration(
                labelText: 'City',
              ),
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

  const WeatherCard({
    super.key,
    required this.city,
  });

  @override
  Widget build(BuildContext context) {
    return Card(
      child: Padding(
        padding: const EdgeInsets.all(24),
        child: Column(
          children: [
            Text(
              city,
              style: const TextStyle(fontSize: 24),
            ),
            const Icon(Icons.cloud, size: 64),
            const Text('5 °C'),
            const Text('Cloudy'),
          ],
        ),
      ),
    );
  }
}