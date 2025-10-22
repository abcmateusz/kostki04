#include <iostream>
#include <vector>
#include <cstdlib>
#include <ctime>

using namespace std;

/************************************************
nazwa: rzutKostkami
opis: Funkcja wykonuje losowania wartości (1–6) dla zadanej liczby kostek do gry.
parametry:
    - liczbaKostek: liczba całkowita określająca, ile kostek należy rzucić.
zwracany typ i opis:
    - vector<int>: wektor przechowujący wyniki wszystkich rzutów kostkami.
autor: Mateusz Staszek 4Tf
************************************************/
vector<int> rzutKostkami(int liczbaKostek) {
    vector<int> rzuty;
    for (int i = 0; i < liczbaKostek; i++) {
        int oczka = rand() % 6 + 1;
        rzuty.push_back(oczka);
    }
    return rzuty;
}

/************************************************
nazwa: policzPunkty
opis: Funkcja oblicza punkty za wyrzucone kostki. Punkty przyznawane są tylko
      za wartości oczek, które pojawiły się co najmniej dwa razy.
parametry:
    - rzuty: stała referencja do wektora z wynikami rzutów.
zwracany typ i opis:
    - int: suma punktów uzyskanych za powtarzające się wartości.
autor: Mateusz Staszek 4Tf
************************************************/
int policzPunkty(const vector<int>& rzuty) {
    int punkty = 0;
    int licznik[7] = {0};

    for (int oczka : rzuty) {
        licznik[oczka]++;
    }

    for (int i = 1; i <= 6; i++) {
        if (licznik[i] >= 2) {
            punkty += i * licznik[i];
        }
    }
    return punkty;
}

/************************************************
nazwa: main
opis: Główna funkcja programu. Obsługuje logikę gry:
      - wczytuje liczbę kostek od użytkownika (3–10),
      - wywołuje funkcje rzutKostkami i policzPunkty,
      - wyświetla wyniki rzutów oraz obliczoną liczbę punktów,
      - umożliwia powtarzanie rozgrywki aż do decyzji zakończenia.
parametry: brak
zwracany typ i opis:
    - int: kod zakończenia programu (0 oznacza zakończenie poprawne).
autor: Mateusz Staszek 4Tf
************************************************/
int main() {
    srand(time(NULL));
    char decyzja = 't';

    while (decyzja == 't') {
        int liczbaKostek;

        do {
            cout << "podaj liczbe kostek (3-10): ";
            cin >> liczbaKostek;
            if (liczbaKostek < 3 || liczbaKostek > 10) {
                cout << "niepoprawna liczba kostek" << endl;
            }
        } while (liczbaKostek < 3 || liczbaKostek > 10);

        vector<int> rzuty = rzutKostkami(liczbaKostek);

        cout << "Wyniki rzutu:" << endl;
        for (int i = 0; i < liczbaKostek; i++) {
            cout << "Kostka " << i + 1 << ": " << rzuty[i] << endl;
        }

        int punkty = policzPunkty(rzuty);
        cout << "uzyskane punkty: " << punkty << endl;

        cout << "chcesz zagrac ponownie? (t/n): ";
        cin >> decyzja;
    }

    cout << "Koniec gry." << endl;
    return 0;
}
