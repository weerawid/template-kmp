//
//  ContentView.swift
//  iosApp
//
//  Created by w.nitinunchaiyakul on 30/11/2569 BE.
//

import SwiftUI
import Shared

struct ShareComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }


    func updateUIViewController(_ uiViewController: UIViewControllerType, context: Context) {

    }
}

struct ContentView: View {
    var body: some View {
        ShareComposeView()
            .ignoresSafeArea()
    }
}

#Preview {
    ContentView()
}
