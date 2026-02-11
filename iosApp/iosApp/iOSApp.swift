import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    init() {
        DIModuleKt.doInitKoin()
    }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}