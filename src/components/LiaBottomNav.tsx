import { LayoutDashboard, Landmark, Sparkles, Settings } from 'lucide-react';
import { LIA_SECTIONS, LiaSection } from '../types';

interface LiaBottomNavProps {
  selectedSection: LiaSection;
  onSelectSection: (section: LiaSection) => void;
}

const SECTION_ICONS: Record<LiaSection, typeof LayoutDashboard> = {
  [LiaSection.Dashboard]: LayoutDashboard,
  [LiaSection.Akademi]: Landmark,
  [LiaSection.Studio]: Sparkles,
  [LiaSection.Pengaturan]: Settings,
};

export function LiaBottomNav({ selectedSection, onSelectSection }: LiaBottomNavProps) {
  return (
    <nav
      aria-label="Navigasi bawah"
      className="fixed right-0 bottom-0 left-0 z-40 border-t border-[var(--lia-border)] bg-[#FFFFFF]/95 backdrop-blur-md transition-colors duration-200 dark:bg-[#19263A]/95 md:hidden"
    >
      <div className="mx-auto grid h-16 max-w-lg grid-cols-4 items-center px-2">
        {LIA_SECTIONS.map((section) => {
          const Icon = SECTION_ICONS[section.id];
          const isActive = selectedSection === section.id;

          return (
            <button
              key={section.id}
              type="button"
              onClick={() => onSelectSection(section.id)}
              aria-current={isActive ? 'page' : undefined}
              className="flex min-h-[48px] flex-col items-center justify-center gap-1 rounded-xl px-1 py-1 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:focus-visible:outline-[#9DB9E8]"
            >
              <span
                className={`flex h-7 w-14 items-center justify-center rounded-full transition-colors duration-150 ${
                  isActive
                    ? 'bg-[#243B63]/14 text-[#243B63] dark:bg-[#9DB9E8]/20 dark:text-[#9DB9E8]'
                    : 'text-[#1C2A40]/65 dark:text-[#EAF0FA]/65'
                }`}
              >
                <Icon className="h-[19px] w-[19px]" aria-hidden="true" />
              </span>
              <span
                className={`whitespace-nowrap text-[10px] leading-none tracking-tight ${
                  isActive
                    ? 'font-bold text-[#243B63] dark:text-[#9DB9E8]'
                    : 'font-medium text-[#1C2A40]/70 dark:text-[#EAF0FA]/70'
                }`}
              >
                {section.label}
              </span>
            </button>
          );
        })}
      </div>
    </nav>
  );
}
