export enum LiaSection {
  Dashboard = 'dashboard',
  Akademi = 'akademi',
  Studio = 'studio',
  Pengaturan = 'pengaturan',
}

export interface LiaSectionItem {
  id: LiaSection;
  label: string;
}

export const LIA_SECTIONS: LiaSectionItem[] = [
  { id: LiaSection.Dashboard, label: 'Beranda' },
  { id: LiaSection.Akademi, label: 'Akademi' },
  { id: LiaSection.Studio, label: 'Studio' },
  { id: LiaSection.Pengaturan, label: 'Setelan' },
];
