import SwiftUI
import Shared

/// Starter SwiftUI shell wired to the shared KMP framework (`Shared`).
/// Open in Xcode alongside the generated KMP framework once built on macOS.
struct ContentView: View {
    private let repository: MatchMakerRepository

    init() {
        let database = DatabaseBuilder_iosKt.getDatabaseBuilder().build()
        self.repository = MatchMakerRepository(db: database)
    }

    var body: some View {
        TabView {
            Text("Match (wire HomeViewModel)")
                .tabItem { Label("Match", systemImage: "shuffle") }
            Text("Wardrobe (wire WardrobeViewModel)")
                .tabItem { Label("Wardrobe", systemImage: "tshirt") }
            Text("Outfits (wire OutfitsViewModel)")
                .tabItem { Label("Outfits", systemImage: "sparkles") }
            Text("Planner (wire PlannerViewModel)")
                .tabItem { Label("Planner", systemImage: "calendar") }
            Text("Rules (wire RulesViewModel)")
                .tabItem { Label("Rules", systemImage: "paintpalette") }
            Text("Settings (wire SettingsViewModel)")
                .tabItem { Label("Settings", systemImage: "gear") }
        }
    }
}
