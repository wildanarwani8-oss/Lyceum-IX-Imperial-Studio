import { LayoutDashboard, Landmark, Sparkles, Settings, Sun, Moon } from 'lucide-react';
import { LIA_SECTIONS, LiaSection } from '../types';

interface LiaTopBarProps {
  darkMode: boolean;
  selectedSection: LiaSection;
  onSelectSection: (section: LiaSection) => void;
  onToggleTheme: () => void;
}

const SECTION_ICONS: Record<LiaSection, typeof LayoutDashboard> = {
  [LiaSection.Dashboard]: LayoutDashboard,
  [LiaSection.Akademi]: Landmark,
  [LiaSection.Studio]: Sparkles,
  [LiaSection.Pengaturan]: Settings,
};

export function LiaTopBar({
  darkMode,
  selectedSection,
  onSelectSection,
  onToggleTheme,
}: LiaTopBarProps) {
  return (
    <header className="sticky top-0 z-30 border-b border-[var(--lia-border)] bg-[#FFFFFF]/95 backdrop-blur-md transition-colors duration-200 dark:bg-[#19263A]/95">
      <div className="mx-auto flex h-14 max-w-4xl items-center justify-between gap-4 px-5 sm:h-16 sm:px-6">
        <button
          type="button"
          onClick={() => onSelectSection(LiaSection.Dashboard)}
          className="flex min-h-[44px] shrink-0 flex-col items-start justify-center text-left focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:focus-visible:outline-[#9DB9E8]"
        >
          <span className="whitespace-nowrap text-base font-extrabold tracking-[0.09em] text-[#1C2A40] dark:text-[#EAF0FA] sm:text-lg">
            LYCEUM | IX
          </span>
          <span className="whitespace-nowrap text-[9px] font-semibold tracking-[0.18em] text-[#C5A66A]">
            FABER LUDENS RENAISSANCE
          </span>
        </button>

        <nav
          aria-label="Navigasi utama"
          className="hidden items-center gap-1 md:flex"
        >
          {LIA_SECTIONS.map((section) => {
            const Icon = SECTION_ICONS[section.id];
            const isActive = selectedSection === section.id;
            return (
              <button
                key={section.id}
                type="button"
                onClick={() => onSelectSection(section.id)}
                aria-current={isActive ? 'page' : undefined}
                className={`inline-flex min-h-[40px] shrink-0 items-center gap-2 whitespace-nowrap rounded-xl px-3.5 py-2 text-sm font-medium transition-colors duration-150 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:focus-visible:outline-[#9DB9E8] ${
                  isActive
                    ? 'bg-[#243B63]/10 font-semibold text-[#243B63] dark:bg-[#9DB9E8]/15 dark:text-[#9DB9E8]'
                    : 'text-[#1C2A40]/70 hover:bg-[#1C2A40]/5 hover:text-[#1C2A40] dark:text-[#EAF0FA]/70 dark:hover:bg-[#EAF0FA]/5 dark:hover:text-[#EAF0FA]'
                }`}
              >
                <Icon className="h-4 w-4 shrink-0" aria-hidden="true" />
                <span>{section.label}</span>
              </button>
            );
          })}
        </nav>

        <button
          type="button"
          onClick={onToggleTheme}
          aria-label={darkMode ? 'Aktifkan mode terang' : 'Aktifkan mode gelap'}
          title={darkMode ? 'Mode terang' : 'Mode gelap'}
          className="flex min-h-[44px] min-w-[44px] shrink-0 items-center justify-center rounded-xl text-[#1C2A40] transition-colors duration-150 hover:bg-[#1C2A40]/5 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:text-[#EAF0FA] dark:hover:bg-[#EAF0FA]/10 dark:focus-visible:outline-[#9DB9E8]"
        >
          {darkMode ? (
            <Sun className="h-5 w-5 text-[#C5A66A]" aria-hidden="true" />
          ) : (
            <Moon className="h-5 w-5 text-[#243B63]" aria-hidden="true" />
          )}
        </button>
      </div>
    </header>
  );
}
