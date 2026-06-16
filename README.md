<div align="center">

<img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRwe93aIWFlx8Yd4u01hO173tsxUejxVErmkg&s" width="100">

# PJATK NAI 25/26
</div>

# Zbiór projektów NAI (MPP 1-7)
 To repozytorium zawiera implementacje algorytmów z zakresu Sztucznej Inteligencji, przygotowane w ramach przedmiotu Narzędzia sztucznej inteligencji (NAI). Projekty mpp1 do mpp5 zostały zaimplementowane w języku Java,a projekty mpp6 i mpp7 w Pythonie.

## Lista projektów

+ MPP1	k-NN	            Klasyfikator k-najbliższych sąsiadów dla zbioru Iris.
+ MPP2	Perceptron	        Implementacja perceptronu (reguła delty) do klasyfikacji binarnej.
+ MPP3	Sieć neuronowa	    Klasyfikacja tekstów języków naturalnych za pomocą sieci pereptronów.
+ MPP4	Naiwny Bayes	    Klasyfikator bayesowski dla zbioru Iris z funkcją wygładzania.
+ MPP5  k-means             Algorytm grupowania k-średnich wraz z entropią
+ MPP6	Problem plecakowy	Porównanie algorytmu siłowego (Brute Force) z heurystycznym.
+ MPP7	Kodowanie Huffmana	Algorytm kompresji danych tekstowych z generowaniem kodów.

##    Struktura katalogów

    /mpp_projects
    │
    ├── MPP1/            # Algorytm KNN
    ├── MPP2/            # Rozpoznawanie irysów na bazie perceptronu
    ├── MPP3/            # Rozpoznawanie języków na podstawie jednowarstwowej sieci neruonowej
    ├── MPP4/            # Klasyfikator Bayesowski
    ├── MPP5/            # Algorytm grupowania k-means
    ├── MPP6/            # Algorytm plecakowy - porównanie podejścia zachłannego i heurystycznego
    ├── MPP7/            # Kodowanie huffmana
    └── README.md        # Ten plik


## Informacje o projektach

1. __MPP 1: k-NN__

    Implementacja oparta na odległości euklidesowej. Program akceptuje dowolną liczbę atrybutów warunkowych.

2. __MPP 2: Perceptron__

    Implementacja klasy Perceptron z metodami Compute oraz Learn. Umożliwia ręczne testowanie wag i progów.

3. __MPP 3: Jednowarstwowa sieć neuronowa__

    Klasyfikacja języków naturalnych na podstawie wektorów proporcji liter (26 znaków alfabetu). Zawiera dwie wersje uczenia: z funkcją skokową oraz z funkcją identycznościową i normalizacją.

4. __MPP 4: Naiwny Bayes__

    Implementacja klasyfikatora z wygładzaniem Laplace’a dla pierwszego atrybutu. Wynikiem jest dokładność oraz macierz omyłek.

5. __MPP 5: K-Means__

    Implementacja algorytmu grupowania na bazie centroidów i entropii.
   
6. __MPP 6: Problem plecakowy__

    Porównanie dokładności i wydajności dla podejścia heurystycznego oraz zachłannego.

7. __MPP 7: Kodowanie Huffmana__

    Algorytm budujący optymalne drzewo prefiksowe. Program zwraca kody liter, zakodowany ciąg binarny oraz łączną liczbę bitów.

### Autor: Kurek Sebastian
