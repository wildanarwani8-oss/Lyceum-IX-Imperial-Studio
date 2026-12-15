import { useEffect, useState } from 'react';
import { DashboardContent } from './components/DashboardContent';
import { LiaBottomNav } from './components/LiaBottomNav';
import { LiaTopBar } from './components/LiaTopBar';
import { SectionPlaceholder } from './components/SectionPlaceholder';
import { SettingsContent } from './components/SettingsContent';
import { LiaSection } from './types';

const THEME_STORAGE_KEY = 'lyceum_ix_dark_mode';

function getInitialDarkMode(): boolean {
  try {
    return window.localStorage.getItem(THEME_STORAGE_KEY) === 'true';
  } catch {
    return false;
  }
}

export function App() {
  const [darkMode, setDarkMode] = useState<boolean>(getInitialDarkMode);
  const [selectedSection, setSelectedSection] = useState<LiaSection>(
    LiaSection.Dashboard,
  );

  useEffect(() => {
    document.documentElement.classList.toggle('dark', darkMode);
    try {
      window.localStorage.setItem(THEME_STORAGE_KEY, String(darkMode));
    } catch {
      // Ignore storage failures in restricted contexts
    }
  }, [darkMode]);

  const toggleTheme = () => {
    setDarkMode((prev) => !prev);
  };

  return (
    <div className="min-h-dvh bg-[#F3F6FC] text-[#1C2A40] transition-colors duration-200 dark:bg-[#101827] dark:text-[#EAF0FA]">
      <LiaTopBar
        darkMode={darkMode}
        selectedSection={selectedSection}
        onSelectSection={setSelectedSection}
        onToggleTheme={toggleTheme}
      />

      <main className="mx-auto max-w-4xl px-5 pt-5 pb-24 sm:px-6 sm:pt-7 md:pb-12">
        {selectedSection === LiaSection.Dashboard && (
          <DashboardContent onNavigate={setSelectedSection} />
        )}

        {selectedSection === LiaSection.Akademi && (
          <SectionPlaceholder
            title="Akademi"
            description="Ruang belajar dan pengembangan pengetahuan."
          />
        )}

        {selectedSection === LiaSection.Studio && (
          <SectionPlaceholder
            title="Studio Kreatif"
            description="Ruang untuk merancang karya yang bermakna."
          />
        )}

        {selectedSection === LiaSection.Pengaturan && (
          <SettingsContent darkMode={darkMode} onToggleTheme={toggleTheme} />
        )}
      </main>

      <LiaBottomNav
        selectedSection={selectedSection}
        onSelectSection={setSelectedSection}
      />
    </div>
  );
}

export default App;
